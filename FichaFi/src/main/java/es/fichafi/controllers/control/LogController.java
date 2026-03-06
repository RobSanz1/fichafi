package es.fichafi.controllers.control;

import org.springframework.stereotype.Controller;

import es.fichafi.services.EmployeeService;
import es.fichafi.services.LogService;

/**
 * Controlador de la Entity de Fichas
 */
@Controller
public class LogController
    {
        //Servicios usados :
        private final EmployeeService employeeService;
        private final LogService logService;

        /**
         * Constructor de LogController.
         *
         * @param employeeService - El servicio de Empleados.
         * @param logService - El servicio de Fichas
         * @param logService - El servicio de Fichas
         */
        public LogController(EmployeeService employeeService, LogService logService)
            {
                this.employeeService = employeeService;
                this.logService = logService;
            }

        //TODO : implementar metodos
    }