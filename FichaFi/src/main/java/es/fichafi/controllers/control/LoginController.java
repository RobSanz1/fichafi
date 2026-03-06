package es.fichafi.controllers.control;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.fichafi.entities.Employee;

/**
 * El controlador de inicio de sesión.
 */
@Controller
@RequestMapping
public class LoginController
    {
        /**
         * Constructor por defecto.
         */
        public LoginController()
            {
                // Constructor por defecto.
            }

        /**
         * Mostramos los datos que va a procesar la página para el inicio de sesión.
         *
         * @param model - El modelo que va a cargar los datos del usuario.
         * @return - El html que va a cargar los datos del modelo.
         */
        @GetMapping("/login")
        public String mostrarFormularioLogin(Model model)
            {
                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

                if (authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getPrincipal()))
                    {
                        return "redirect:/index";
                    }
                model.addAttribute("employee", new Employee());
                return "/login/login";
            }
        /**
         * Redirecciona a /login, al escribir "/".
         * Sobre todo, al acceder a la página web por su ip.
         *
         * @return - La página redirigida; en este caso, /login
         */
        @GetMapping("/")
        public String redireccionInicio()
            {
                return "redirect:/login";
            }
    }