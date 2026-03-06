package es.fichafi.controllers.control;

import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.NoHandlerFoundException;

import es.fichafi.services.EmployeeService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Controlador global de errores para la aplicación.
 *
 * <p>Este {@link ControllerAdvice} captura excepciones lanzadas en los controladores
 * y devuelve respuestas HTML o JSON según el tipo de solicitud. Incluye:
 * <ul>
 *     <li>Manejo de excepciones específicas (NullPointerException, IOException).</li>
 *     <li>Manejo de excepciones generales y Throwable.</li>
 *     <li>Respuestas personalizadas según el código HTTP.</li>
 *     <li>Redirección a login si el usuario no está autenticado o no hay empleados.</li>
 * </ul>
 */
@ControllerAdvice
public class ErrorController
    {
        private final EmployeeService employeeService;
        private final Logger logger = LoggerFactory.getLogger(ErrorController.class);

        /**
         * Constructor que inyecta el servicio de empleados.
         *
         * @param employeeService Servicio para obtener información de usuarios/empleados.
         */
        public ErrorController(EmployeeService employeeService)
            {
                this.employeeService = employeeService;
            }

        /**
         * Comprueba si el acceso actual es inválido.
         *
         * @return {@code true} si el usuario no está autenticado o no hay empleados registrados.
         */
        private boolean invalidAccess()
            {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                return auth == null || !auth.isAuthenticated() || employeeService.getAll().isEmpty();
            }

        /**
         * Llena un {@link Model} con los detalles de una excepción para HTML.
         *
         * @param model Modelo de vista donde se agregan los atributos.
         * @param ex    Excepción capturada.
         * @param title Título descriptivo del error.
         */
        private void fillModel(Model model, Exception ex, String title) 
            {
                model.addAttribute("errorMessage", title);
                model.addAttribute("errorCause", ex.getMessage());
                model.addAttribute("errorCauses", Arrays.stream(ex.getStackTrace())
                                                        .limit(5)
                                                        .map(StackTraceElement::toString)
                                                        .collect(Collectors.joining("<br>")));
            }

        /**
         * Construye un mapa con los detalles de la excepción para respuestas JSON.
         *
         * @param ex           Excepción capturada.
         * @param errorMessage Mensaje principal de error.
         * @return Mapa con detalles listos para enviar en JSON.
         */
        private Map<String, Object> buildJsonResponse(Throwable ex, String errorMessage) 
            {
                Map<String, Object> details = new HashMap<>();
                details.put("error", errorMessage);
                details.put("message", ex.getMessage());
                details.put("timestamp", new Date());
                details.put("details", Arrays.stream(ex.getStackTrace())
                                            .limit(5)
                                            .map(StackTraceElement::toString)
                                            .collect(Collectors.toList()));
                return details;
            }

        // ======================================================
        // Manejadores de errores HTML
        // ======================================================

        /**
         * Maneja excepciones comunes en HTML (NullPointerException, IOException, Exception).
         *
         * @param ex    Excepción capturada.
         * @param model Modelo de vista para pasar datos a la plantilla.
         * @return Nombre de la plantilla de error o redirección a login.
         */
        @ExceptionHandler({NullPointerException.class, IOException.class, Exception.class})
        public String handleHtmlExceptions(Exception ex, Model model)
            {
                if (invalidAccess())
                    {
                        return "redirect:/login";
                    }

                logger.error("Error HTML capturado: ", ex);
                fillModel(model, ex, "Se ha producido un error");
                return "error";
            }

        /**
         * Maneja errores HTTP genéricos y otros Throwables en HTML.
         *
         * @param request Solicitud HTTP actual.
         * @param model   Modelo de vista.
         * @return Nombre de la plantilla de error con mensaje basado en el código HTTP.
         */
        @ExceptionHandler(Throwable.class)
        public String handleHtmlServerErrors(HttpServletRequest request, Model model)
            {
                if (invalidAccess())
                    {
                        return "redirect:/login";
                    }

                Object statusObj = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
                int status = Optional.ofNullable(statusObj)
                                    .map(Object::toString)
                                    .map(Integer::valueOf)
                                    .orElse(500);

                String message = switch (status)
                    {
                        case 400 -> "Error 400 - Petición incorrecta.";
                        case 401 -> "Error 401 - No autorizado.";
                        case 403 -> "Error 403 - Acceso prohibido.";
                        case 404 -> "Error 404 - Página no encontrada.";
                        case 500 -> "Error 500 - Error interno del servidor.";
                        case 503 -> "Error 503 - Servicio no disponible.";
                        default -> "Error " + status;
                    };

                logger.warn("Error HTTP HTML capturado: {}", status);
                model.addAttribute("errorMessage", message);
                model.addAttribute("errorCause", "Ocurrió un problema en el servidor.");
                return "error";
            }

        // ======================================================
        // Manejadores de errores JSON
        // ======================================================

        /**
         * Maneja excepciones generales en JSON.
         *
         * @param ex Excepción capturada.
         * @return ResponseEntity con detalles del error en JSON y status 500.
         */
        @ExceptionHandler(Exception.class)
        @ResponseBody
        public ResponseEntity<Map<String, Object>> handleJsonExceptions(Exception ex)
            {
                logger.error("Error JSON capturado: ", ex);
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(buildJsonResponse(ex, "Error interno del servidor"));
            }

        /**
         * Maneja errores 404 para JSON (NoHandlerFoundException).
         *
         * @param ex Excepción capturada.
         * @return ResponseEntity con detalles del error en JSON y status 404.
         */
        @ExceptionHandler(NoHandlerFoundException.class)
        @ResponseBody
        public ResponseEntity<Map<String, Object>> handleJson404(NoHandlerFoundException ex)
            {
                logger.error("Error JSON 404 capturado: ", ex);
                Map<String, Object> details = new HashMap<>();
                details.put("error", "Recurso no encontrado");
                details.put("message", ex.getMessage());
                details.put("path", ex.getRequestURL());
                details.put("timestamp", new Date());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(details);
            }

        /**
         * Maneja Throwables genéricos en JSON, incluyendo errores HTTP.
         *
         * @param request Solicitud HTTP actual.
         * @param ex      Throwable capturado.
         * @return ResponseEntity con detalles del error y status correspondiente.
         */
        @ExceptionHandler(Throwable.class)
        @ResponseBody
        public ResponseEntity<Map<String, Object>> handleJsonServerErrors(HttpServletRequest request, Throwable ex)
            {
                logger.error("Error JSON del servidor capturado: ", ex);

                Object statusObj = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
                int status = Optional.ofNullable(statusObj)
                                    .map(Object::toString)
                                    .map(Integer::valueOf)
                                    .orElse(500);

                HttpStatus httpStatus = (status >= 400 && status < 500) ? HttpStatus.valueOf(status) : HttpStatus.INTERNAL_SERVER_ERROR;

                return ResponseEntity.status(httpStatus).body(buildJsonResponse(ex, "Ocurrió un problema en el servidor"));
            }
    }