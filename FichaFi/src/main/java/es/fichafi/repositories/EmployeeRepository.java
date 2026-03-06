package es.fichafi.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import es.fichafi.entities.Employee;
import es.fichafi.entities.Roles;

/**
 * Repositorio para la entidad Employee.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>
    {
        // ==============================
        // Métodos de búsqueda por credenciales.
        // ==============================

        /**
         * Busca un Employee por su nombre de usuario.
         *
         * @param username - Nombre de usuario del empleado.
         * @return - Optional con el Employee correspondiente.
         */
        @Query("SELECT e FROM Employee e WHERE e.username = :username")
        Optional<Employee> findByUsername(@Param("username") String username);

        /**
         * Verifica si existe un Employee con el nombre de usuario especificado.
         *
         * @param username - Nombre de usuario.
         * @return - true si existe, false en caso contrario.
         */
        @Query("SELECT COUNT(e) > 0 FROM Employee e WHERE e.username = :username")
        boolean existsByUsername(@Param("username") String username);

        // ==============================
        // Métodos de búsqueda por datos personales.
        // ==============================

        /**
         * Busca Employees por DNI exacto.
         *
         * @param dni - DNI del empleado.
         * @return - Optional con el Employee encontrado.
         */
        @Query("SELECT e FROM Employee e WHERE e.dni = :dni")
        List<Employee> findByDni(@Param("dni") String dni);

        /**
         * Busca Employees cuyo nombre contenga el texto especificado.
         *
         * @param nombre - Texto parcial o completo del nombre.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.nombre LIKE %:nombre%")
        List<Employee> findByNombre(@Param("nombre") String nombre);

        /**
         * Busca Employees por primer apellido exacto.
         *
         * @param primerApellido - Primer apellido del empleado.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.primerApellido = :primerApellido")
        List<Employee> findByPrimerApellido(@Param("primerApellido") String primerApellido);

        /**
         * Busca Employees por segundo apellido exacto.
         *
         * @param segundoApellido - Segundo apellido del empleado.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.segundoApellido = :segundoApellido")
        List<Employee> findBySegundoApellido(@Param("segundoApellido") String segundoApellido);

        /**
         * Busca Employees por correo electrónico exacto.
         *
         * @param email - Email del empleado.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.email = :email")
        List<Employee> findByEmail(@Param("email") String email);

        /**
         * Busca Employees por teléfono exacto.
         *
         * @param telefono - Teléfono del empleado.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.telefono = :telefono")
        List<Employee> findByTelefono(@Param("telefono") String telefono);


        // ==============================
        // Métodos de búsqueda por rol.
        // ==============================

        /**
         * Busca Employees por rol.
         *
         * @param rol - Rol del empleado.
         * @return - Lista de empleados con ese rol.
         */
        @Query("SELECT e FROM Employee e WHERE e.rol = :rol")
        List<Employee> findByRol(@Param("rol") Roles rol);


        // ==============================
        // Métodos de búsqueda por datos laborales.
        // ==============================

        /**
         * Busca Employees por puesto exacto.
         *
         * @param puesto - Puesto del empleado.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.puesto = :puesto")
        List<Employee> findByPuesto(@Param("puesto") String puesto);

        /**
         * Busca Employees por asignación exacta.
         *
         * @param asignacion - Asignación del empleado.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT e FROM Employee e WHERE e.asignacion = :asignacion")
        List<Employee> findByAsignacion(@Param("asignacion") String asignacion);

        /**
         * Busca Employees que pertenezcan a una Company concreta mediante su ID.
         *
         * @param companyId - ID de la compañía.
         * @return - Lista de empleados asociados a esa compañía.
         */
        @Query("SELECT e FROM Employee e JOIN e.companies c WHERE c.id = :companyId")
        List<Employee> findByCompanyId(@Param("companyId") Long companyId);

    }