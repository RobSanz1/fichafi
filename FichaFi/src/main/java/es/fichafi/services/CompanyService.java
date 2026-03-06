package es.fichafi.services;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import es.fichafi.entities.Company;
import es.fichafi.entities.Employee;
import es.fichafi.interfaces.CompanyInterface;
import es.fichafi.repositories.CompanyRepository;
import es.fichafi.repositories.EmployeeRepository;

/**
 * Servicio para gestionar las Compañías.
 * Implementa las acciones definidas en la interfaz CompanyInterface.
 * Gestiona operaciones CRUD y coherencia en relaciones ManyToMany.
 */
@Service
public class CompanyService implements CompanyInterface
    {
        // ==============================
        // Repositorios
        // ==============================

        private final CompanyRepository companyRepository;
        private final EmployeeRepository employeeRepository;

        /**
         * Constructor del servicio de Company.
         *
         * @param companyRepository - Repositorio de Company.
         * @param employeeRepository - Repositorio de Employee.
         */
        public CompanyService(CompanyRepository companyRepository,EmployeeRepository employeeRepository)
            {
                this.companyRepository = companyRepository;
                this.employeeRepository = employeeRepository;
            }

        // ==============================
        // Operaciones CRUD
        // ==============================

        /**
         * Añadir o actualizar una Company.
         *
         * Gestiona correctamente la relación ManyToMany con Employee.
         *
         * @param company - La Compañía a añadir.
         */
        @Override
        public void add(Company company)
            {
                if (company == null)
                    return;

                if (company.getId() != null)
                    {
                        companyRepository.findById(company.getId()).ifPresentOrElse
                            (
                                existente ->
                                    {
                                        existente.setNombre(company.getNombre());
                                        existente.setDireccion(company.getDireccion());
                                        existente.setTelefono(company.getTelefono());
                                        existente.setEmail(company.getEmail());
                                        existente.setCif(company.getCif());
                                        existente.setLogo(company.getLogo());
                                        existente.setSector(company.getSector());
                                        existente.setHorarios(company.getHorarios());

                                        if (company.getEmployees() != null)
                                            {
                                                existente.getEmployees().clear();

                                                for (Employee e : company.getEmployees())
                                                    {
                                                        employeeRepository.findById(e.getId()).ifPresent(emp ->
                                                            {
                                                                existente.getEmployees().add(emp);
                                                                if (!emp.getCompanies().contains(existente))
                                                                    {
                                                                        emp.getCompanies().add(existente);
                                                                    }
                                                            });
                                                    }
                                            }

                                        companyRepository.save(existente);
                                    },
                            () ->
                            {
                                sincronizarRelaciones(company);
                                companyRepository.save(company);
                            }
                        );
                    }
                else
                    {
                        sincronizarRelaciones(company);
                        companyRepository.save(company);
                    }
                }

        /**
         * Añadir una Company por su ID si existe.
         *
         * @param ID - ID de la Compañía
         */
        @Override
        public void addByID(Long ID)
            {
                companyRepository.findById(ID).ifPresent(this::add);
            }

        /**
         * Eliminar una Company asegurando consistencia en la relación ManyToMany.
         *
         * @param company - La Compañía para eliminar.
         */
        @Override
        public void remove(Company company)
            {
                if (company == null)
                    return;

                if (company.getEmployees() != null)
                    {
                        for (Employee e : company.getEmployees())
                            {
                                e.getCompanies().remove(company);
                                employeeRepository.save(e);
                            }
                    }

                companyRepository.delete(company);
            }

        /**
         * Eliminar una Company por su ID.
         *
         * @param ID - ID de la Compañía
         */
        @Override
        public void removeByID(Long ID)
            {
                companyRepository.findById(ID).ifPresent(this::remove);
            }

        /**
         * Obtener Company por ID.
         *
         * @param ID - ID de la Compañía
         * @return - La Compañía buscada.
         */
        @Override
        public Company getByID(Long ID)
            {
                return companyRepository.findById(ID).orElse(null);
            }

        /**
         * Obtener todas las Companies.
         *
         * @return - La lista de Compañías que hay.
         */
        @Override
        public List<Company> getAll()
            {
                return companyRepository.findAll();
            }


        /**
         * Obtener Companies según atributo y valor.
         *
         * @param atrib - Nombre del atributo.
         * @param value - Valor del atributo.
         * @return - Lista de Companies que cumplen la condición.
         */
        @Override
        public List<Company> getBy(String atrib, String value)
            {
                if (atrib == null || atrib.isEmpty() || value == null || value.isEmpty())
                    {
                        return getAll();
                    }

                switch (atrib.toLowerCase())
                    {
                        case "nombre" ->
                            {
                                return companyRepository.findByNombre(value)
                                        .map(Collections::singletonList)
                                        .orElse(Collections.emptyList());
                            }

                        case "cif" ->
                            {
                                return companyRepository.findByCif(value)
                                        .map(Collections::singletonList)
                                        .orElse(Collections.emptyList());
                            }

                        case "direccion" ->
                            {
                                return companyRepository.findByDireccion(value);
                            }

                        case "telefono" ->
                            {
                                return companyRepository.findByTelefono(value);
                            }

                        case "email" ->
                            {
                                return companyRepository.findByEmail(value);
                            }

                        case "sector" ->
                            {
                                return companyRepository.findBySector(value);
                            }

                        case "employee" ->
                            {
                                try
                                    {
                                        return companyRepository.findByEmployeeId(Long.valueOf(value));
                                    }
                                catch (NumberFormatException e)
                                    {
                                        return Collections.emptyList();
                                    }
                            }

                        default ->
                            {
                                return Collections.emptyList();
                            }
                    }
            }

        // Métodos auxiliares privados

        /**
         * Sincroniza correctamente la relación ManyToMany entre Company y Employee.
         *
         * @param company - La Compañía a sincronizar.
         */
        private void sincronizarRelaciones(Company company)
            {
                if (company.getEmployees() == null)
                    return;

                for (Employee e : company.getEmployees())
                    {
                        employeeRepository.findById(e.getId()).ifPresent
                            (
                                emp ->
                                    {
                                        if (!emp.getCompanies().contains(company))
                                            {
                                                emp.getCompanies().add(company);
                                            }
                                    }
                            );
                    }
            }
    }