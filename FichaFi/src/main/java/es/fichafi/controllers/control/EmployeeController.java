package es.fichafi.controllers.control;

import org.springframework.stereotype.Controller;

import es.fichafi.services.CompanyService;
import es.fichafi.services.EmployeeService;

/**
 * Controlador de la entity de Empleados.
*/
@Controller
public class EmployeeController
    {
        //Servicios usados:

        private final CompanyService companyService;
        private final EmployeeService employeeService;

        /**
         * Constructor de EmployeeController.
         *
         * @param companyService - El servicio de la entity de Compañía.
         * @param employeeService - El servicio de la entity de Empleado.
         */
        public EmployeeController(CompanyService companyService, EmployeeService employeeService)
            {
                this.companyService = companyService;
                this.employeeService = employeeService;
            }

        //TODO : implementar metodos
    }
