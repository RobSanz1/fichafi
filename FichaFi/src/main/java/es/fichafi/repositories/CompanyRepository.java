package es.fichafi.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import es.fichafi.entities.Company;

/**
 * Repositorio para la entidad Company.
 */
@Repository
public interface CompanyRepository extends JpaRepository<Company, Long>
    {
        // ==============================
        // Métodos de búsqueda por datos identificativos.
        // ==============================

        /**
         * Busca una Company por su nombre exacto.
         *
         * @param nombre - Nombre de la compañía.
         * @return - Optional con la Company correspondiente.
         */
        @Query("SELECT c FROM Company c WHERE c.nombre = :nombre")
        Optional<Company> findByNombre(@Param("nombre") String nombre);

        /**
         * Verifica si existe una Company con el nombre especificado.
         *
         * @param nombre - Nombre de la compañía.
         * @return - true si existe, false en caso contrario.
         */
        @Query("SELECT COUNT(c) > 0 FROM Company c WHERE c.nombre = :nombre")
        boolean existsByNombre(@Param("nombre") String nombre);

        /**
         * Busca una Company por su CIF exacto.
         *
         * @param cif - CIF de la compañía.
         * @return - Optional con la Company encontrada.
         */
        @Query("SELECT c FROM Company c WHERE c.cif = :cif")
        Optional<Company> findByCif(@Param("cif") String cif);

        /**
         * Verifica si existe una Company con el CIF especificado.
         *
         * @param cif - CIF de la compañía.
         * @return - true si existe, false en caso contrario.
         */
        @Query("SELECT COUNT(c) > 0 FROM Company c WHERE c.cif = :cif")
        boolean existsByCif(@Param("cif") String cif);


        // ==============================
        // Métodos de búsqueda por datos de contacto.
        // ==============================

        /**
         * Busca compañías por dirección exacta.
         *
         * @param direccion - Dirección de la compañía.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT c FROM Company c WHERE c.direccion = :direccion")
        List<Company> findByDireccion(@Param("direccion") String direccion);

        /**
         * Busca compañías por teléfono exacto.
         *
         * @param telefono - Teléfono de la compañía.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT c FROM Company c WHERE c.telefono = :telefono")
        List<Company> findByTelefono(@Param("telefono") String telefono);

        /**
         * Busca compañías por email exacto.
         *
         * @param email - Email de la compañía.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT c FROM Company c WHERE c.email = :email")
        List<Company> findByEmail(@Param("email") String email);


        // ==============================
        // Métodos de búsqueda por sector.
        // ==============================

        /**
         * Busca compañías cuyo sector contenga el texto especificado.
         *
         * @param sector - Texto parcial o completo del sector.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT c FROM Company c WHERE c.sector LIKE %:sector%")
        List<Company> findBySector(@Param("sector") String sector);


        // ==============================
        // Métodos de búsqueda por relaciones.
        // ==============================

        /**
         * Busca compañías que tengan asociado un Employee concreto mediante su ID.
         *
         * @param employeeId - ID del empleado.
         * @return - Lista de compañías asociadas a dicho empleado.
         */
        @Query("SELECT c FROM Company c JOIN c.employees e WHERE e.id = :employeeId")
        List<Company> findByEmployeeId(@Param("employeeId") Long employeeId);
    }