package es.fichafi.controllers.control;

import org.springframework.stereotype.Controller;

import es.fichafi.services.CompanyService;
import es.fichafi.services.EmployeeService;

/**
 * Controlador de la Entity de Compañías.
 */
@Controller
public class CompanyController
    {
        //Servicios usados :
        private final EmployeeService employeeService;
        private final CompanyService companyService;

        public CompanyController(EmployeeService employeeService, CompanyService companyService)
            {
                this.employeeService = employeeService;
                this.companyService = companyService;
            }

        //TODO : implementar metodos
    }
