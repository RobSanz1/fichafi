package es.fichafi.controllers.control;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import es.fichafi.services.EmployeeService;

/**
 * Controlador principal que maneja las peticiones relacionadas con la página de inicio.
 *
 * Este controlador gestiona el acceso al índice de la aplicación web,
 * desde la ruta "/index".
 */
@Controller
public class IndexController
    {
        // Servicios utilizados :
        private final EmployeeService employeeService;

        /**
         * Constructor de IndexController.
         *
         * @param employeeService - El Servicio de Empleados.
         */
        public IndexController(EmployeeService employeeService)
            {
                this.employeeService = employeeService;
            }

        /**
         * Muestra la página de inicio cuando el Usuario accede mediante la ruta "/index".
         *
         * @param model - El modelo utilizado para enviar atributos a la vista.
         * @param authentication - El objeto que contiene la información del usuario autenticado.
         * @return - El nombre de la vista Thymeleaf que representa la página de inicio ("index/index").
         */
        @GetMapping("/index")
        public String showIndex(Model model, Authentication authentication)
            {
                model.addAttribute("employee", employeeService.getByUsername(authentication.getName()));
                return "index/index";
            }
    }