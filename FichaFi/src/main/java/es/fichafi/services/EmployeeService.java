package es.fichafi.services;

import java.util.Collections;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import es.fichafi.entities.Company;
import es.fichafi.entities.Employee;
import es.fichafi.entities.Log;
import es.fichafi.entities.Roles;
import es.fichafi.interfaces.EmployeeInterface;
import es.fichafi.repositories.CompanyRepository;
import es.fichafi.repositories.EmployeeRepository;
import es.fichafi.repositories.LogRepository;

/**
 * Servicio que gestiona todas las operaciones CRUD de la entity de Empleado
 */
@Service
public class EmployeeService implements EmployeeInterface, UserDetailsService, CommandLineRunner
    {
        // Repositorios usados :
        private final EmployeeRepository employeeRepository;
        private final CompanyRepository companyRepository;
        private final LogRepository logRepository;
        private final PasswordEncoder passwordEncoder;

        /**
         *Constructor del servicio que inicializa los repositorios mencionados.
         *
         * @param employeeRepository - El repositorio de Empleados
         * @param companyRepository - El repositorio de la Compañía
         * @param logRepository - El repositorio de la Ficha
         * @param passwordEncoder - El codificador de contraseñas del Empleado
         */
        public EmployeeService(EmployeeRepository employeeRepository,CompanyRepository companyRepository,LogRepository logRepository,PasswordEncoder passwordEncoder)
            {
                this.employeeRepository = employeeRepository;
                this.companyRepository = companyRepository;
                this.logRepository = logRepository;
                this.passwordEncoder = passwordEncoder;
            }

        // CRUD

        /**
         * Añade/Actualiza un Empleado a la base de datos.
         *
         * @param employee - El Empleado a añadir.
         */
        @SuppressWarnings("null")
        @Override
        public void add(Employee employee)
            {
                if (employee == null)
                    return;

                if (employee.getId() != null)
                    {
                        employeeRepository.findById(employee.getId()).ifPresentOrElse
                            (
                                existente ->
                                    {
                                        existente.setUsername(employee.getUsername());
                                        existente.setRol(employee.getRol());
                                        existente.setDni(employee.getDni());
                                        existente.setNombre(employee.getNombre());
                                        existente.setPrimerApellido(employee.getPrimerApellido());
                                        existente.setSegundoApellido(employee.getSegundoApellido());
                                        existente.setEmail(employee.getEmail());
                                        existente.setTelefono(employee.getTelefono());
                                        existente.setDireccion(employee.getDireccion());
                                        existente.setPais(employee.getPais());
                                        existente.setAsignacion(employee.getAsignacion());
                                        existente.setPuesto(employee.getPuesto());
                                        existente.setSalario(employee.getSalario());
                                        existente.setHorarios(employee.getHorarios());
                                        existente.setFoto(employee.getFoto());

                                        actualizarPassword(existente, employee.getPassword());

                                        if (employee.getLogs() != null)
                                            {
                                                employee.getLogs().forEach(l -> l.setEmployee(existente));
                                                existente.setLogs(employee.getLogs());
                                            }

                                        if (employee.getCompanies() != null)
                                            {
                                                existente.getCompanies().clear();

                                                for (Company c : employee.getCompanies())
                                                    {
                                                        companyRepository.findById(c.getId()).ifPresent
                                                            (
                                                                comp ->
                                                                    {
                                                                        existente.getCompanies().add(comp);
                                                                        if (!comp.getEmployees().contains(existente))
                                                                            {
                                                                                comp.getEmployees().add(existente);
                                                                            }
                                                                    }
                                                            );
                                                    }
                                            }

                                        employeeRepository.save(existente);
                                    },
                                    () ->
                                    {
                                        prepararNuevoEmpleado(employee);
                                        employeeRepository.save(employee);
                                    }
                            );
                    }
                else
                    {
                        prepararNuevoEmpleado(employee);
                        employeeRepository.save(employee);
                    }
            }

        /**
         *Añade un Empleado por su ID.
         *
         *@param ID - El ID del Empleado a añadir.
        */
        @Override
        public void addByID(Long ID)
            {
                employeeRepository.findById(ID).ifPresent(this::add);
            }

        /**
         * Elimina un Empleado de la base de datos.
         *
         * @param employee - El Empleado a eliminar.
         */
        @Override
        public void remove(Employee employee)
            {
                if (employee == null)
                    return;

                if (employee.getLogs() != null)
                    {
                        for (Log l : employee.getLogs())
                            {
                                l.setEmployee(null);
                                logRepository.save(l);
                            }
                    }

                if (employee.getCompanies() != null)
                    {
                        for (Company c : employee.getCompanies())
                            {
                                c.getEmployees().remove(employee);
                                companyRepository.save(c);
                            }
                    }

                employeeRepository.delete(employee);
            }

        /**
         * Elimina un Empleado por medio de su ID.
         *
         * @param ID - el ID del  Empleado a eliminar.
         * */
        @Override
        public void removeByID(Long ID)
            {
                employeeRepository.findById(ID).ifPresent(this::remove);
            }

        /**
         * Obtiene un empleado por medio de su ID.
         *
         * @param ID - El ID del empleado a obtener.
         * @return - El empleado a obtener.
         *  */
        @Override
        public Employee getByID(Long ID)
            {
                return employeeRepository.findById(ID).orElse(null);
            }

        /**
         * Obtiene la lista con todos los Empleados.
         *
         * @return - La lista con todos los Empleados.
         *  */
        @Override
        public List<Employee> getAll()
            {
                return employeeRepository.findAll();
            }

        // ===============================
        // Búsquedas dinámicas
        // ===============================

        /**
         * Obtiene una lista de Empleados que cumplan los siguientes aspectos.
         *
         * @param atrib - El atributo del Empleado a buscar.
         * @param value - El valor del atributo del Empleado.
         * @return - La lista de Empleados que cumplen dicha condición.
        */
        @Override
        public List<Employee> getBy(String atrib, String value)
            {
                if (atrib == null || atrib.isEmpty() || value == null || value.isEmpty())
                    {
                        return getAll();
                    }

                switch (atrib.toLowerCase())
                    {
                        case "username" ->
                            {
                                return employeeRepository.findByUsername(value)
                                        .map(Collections::singletonList)
                                        .orElse(Collections.emptyList());
                            }

                        case "dni" ->
                            {
                                return employeeRepository.findByDni(value);
                            }

                        case "asignacion" ->
                            {
                                return employeeRepository.findByAsignacion(value);
                            }

                        case "puesto" ->
                            {
                                return employeeRepository.findByPuesto(value);
                            }


                        case "rol" ->
                            {

                                    try
                                        {
                                            return employeeRepository.findByRol(Roles.valueOf(value.toUpperCase()));
                                        }
                                    catch (IllegalArgumentException e)
                                        {
                                            return Collections.emptyList();
                                        }
                            }

                        case "company" ->
                            {
                                return employeeRepository.findByCompanyId(Long.valueOf(value));
                            }

                        default ->
                            {
                                return Collections.emptyList();
                            }
                    }
            }

            // Spring Security

            /**
             * Obtener un Empleado por su nombre de usuario (username).
             *
             * @param username - El Nombre de usuario a buscar.
             * @return - El Usuario correspondiente al nombre de Usuario.
             * @throws UsernameNotFoundException - Si no se encuentra el Usuario.
             */
            public Employee getByUsername(String username)
                {
                    return employeeRepository.findByUsername(username)
                        .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado."));
                }

            /**
             * Carga un Empleado, como un Usuario, para ser cargado por el gestor de Usuarios.
             *
             * @param username - El nombre del Usuario a cargar.
             */
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
                {
                    return employeeRepository.findByUsername(username)
                            .filter(e -> e.getUsername() != null && e.getPassword() != null && e.getRol() != null)
                            .map
                                (
                                    e ->
                                        new User
                                            (
                                                    e.getUsername(),
                                                    e.getPassword(),
                                                    AuthorityUtils.createAuthorityList("ROLE_" + e.getRol().name())
                                            )
                                )
                            .orElseThrow(() -> new UsernameNotFoundException("Empleado no encontrado o datos inválidos: " + username));
                }

        /**
         *Valida si la contraseña del Empleado coincide con hash de la contraseña.
         *
         * @param id - El Empleado buscado por su ID.
         * @param password - La contraseña a comprobar.
         * @return - Si cumple dicha condición.
         */
        public boolean validarEmpleado(Long id, String password)
            {
                return employeeRepository.findById(id)
                        .map(e -> passwordEncoder.matches(password, e.getPassword()))
                        .orElse(false);
            }

        // Métodos auxiliares

        /**
         *Actualiza la contraseña de un Empleado por una nueva.
         *
         * @param existente - El Empleado existente a gestionar
         * @param nuevaPassword - La contraseña nueva para el Empleado
         */
        private void actualizarPassword(Employee existente, String nuevaPassword)
            {
                if (nuevaPassword == null)
                    return;

                String passwordActual = existente.getPassword();

                if (!nuevaPassword.equals(passwordActual))
                    {
                        if (!nuevaPassword.startsWith("$2a$") && !nuevaPassword.startsWith("$2b$") && !nuevaPassword.startsWith("$2y$"))
                            {
                                existente.setPassword(passwordEncoder.encode(nuevaPassword));
                            }
                        else
                            {
                                existente.setPassword(nuevaPassword);
                            }
                    }
            }

        /**
         * Prepara un Empleado nuevo listo para guardar.
         *
         * @param employee - El Empleado para preparar.
         */
        private void prepararNuevoEmpleado(Employee employee)
            {
                if (employee.getPassword() != null && !employee.getPassword().startsWith("$2a$") &&!employee.getPassword().startsWith("$2b$") &&!employee.getPassword().startsWith("$2y$"))
                    {
                        employee.setPassword(passwordEncoder.encode(employee.getPassword()));
                    }

                if (employee.getLogs() != null)
                    {
                        employee.getLogs().forEach(l -> l.setEmployee(employee));
                    }

                if (employee.getCompanies() != null)
                    {
                        employee.getCompanies().forEach(c ->
                            {
                                if (!c.getEmployees().contains(employee))
                                    {
                                        c.getEmployees().add(employee);
                                    }
                            });
                    }
            }

        /**
         *  Cuando se ejecuta la applicación, se genera automáticamente un Empleado administrador
         *  que usa como nombre y contraseña variables de entorno, hasheando la contraseña con BCrypt.
         *
         * @param args - Los argumentos de ejecución.
         * */
        @Override
        public void run(String... args)
            {
                String adminUsername = System.getenv("APP_ADMIN_USERNAME");
                String adminPassword = System.getenv("APP_ADMIN_PASSWORD");

                if (adminUsername == null || adminUsername.isBlank() || adminPassword == null || adminPassword.isBlank())
                    {
                        throw new IllegalStateException("Las variables de entorno APP_ADMIN_USERNAME y APP_ADMIN_PASSWORD deben estar definidas");
                    }

                if (employeeRepository.findByUsername(adminUsername).isEmpty())
                    {
                        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

                        add
                            (
                                new Employee
                                    (
                                        null,
                                        adminUsername,
                                        encoder.encode(adminPassword),
                                        Roles.ADMIN,
                                        null,
                                        null,
                                        "Admin",
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        0,
                                        null,
                                        null
                                    )
                            );
                    }
            }
    }