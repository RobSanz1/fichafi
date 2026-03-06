package es.fichafi.repositories;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import es.fichafi.entities.Log;

/**
 * Repositorio para la entidad Log.
 */
@Repository
public interface LogRepository extends JpaRepository<Log, Long>
    {
        // ==============================
        // Métodos de búsqueda por fecha y hora.
        // ==============================

        /**
         * Busca todos los registros Log que coincidan exactamente con la fecha y hora dadas.
         *
         * @param fechaHora - Fecha y hora exactas del registro.
         * @return - Lista de Logs que coinciden con esa fecha y hora.
         */
        @Query("SELECT l FROM Log l WHERE l.fechaHora = :fechaHora")
        List<Log> findByFechaHora(@Param("fechaHora") LocalDateTime fechaHora);

        /**
         * Busca todos los registros Log posteriores a una fecha y hora determinadas.
         *
         * @param fechaHora - Fecha y hora mínima.
         * @return - Lista de Logs posteriores a la fecha indicada.
         */
        @Query("SELECT l FROM Log l WHERE l.fechaHora > :fechaHora")
        List<Log> findByFechaHoraAfter(@Param("fechaHora") LocalDateTime fechaHora);

        /**
         * Busca todos los registros Log anteriores a una fecha y hora determinadas.
         *
         * @param fechaHora - Fecha y hora máxima.
         * @return - Lista de Logs anteriores a la fecha indicada.
         */
        @Query("SELECT l FROM Log l WHERE l.fechaHora < :fechaHora")
        List<Log> findByFechaHoraBefore(@Param("fechaHora") LocalDateTime fechaHora);

        // ==============================
        // Métodos de búsqueda por IP y User Agent.
        // ==============================

        /**
         * Busca registros Log que coincidan exactamente con la IP dada.
         *
         * @param ip - Dirección IP.
         * @return - Lista de Logs con esa IP.
         */
        @Query("SELECT l FROM Log l WHERE l.ip = :ip")
        List<Log> findByIp(@Param("ip") String ip);

        /**
         * Busca registros Log que contengan parcialmente el texto especificado en el User Agent.
         *
         * @param userAgent - Texto parcial o completo del User Agent.
         * @return - Lista de coincidencias.
         */
        @Query("SELECT l FROM Log l WHERE l.userAgent LIKE %:userAgent%")
        List<Log> findByUserAgent(@Param("userAgent") String userAgent);


        // ==============================
        // Métodos de búsqueda por Empleado.
        // ==============================

        /**
         * Busca todos los registros Log asociados a un empleado concreto mediante su ID.
         *
         * @param employeeId - Identificador del empleado.
         * @return - Lista de Logs asociados al empleado.
         */
        @Query("SELECT l FROM Log l WHERE l.employee.id = :employeeId")
        List<Log> findByEmployeeId(@Param("employeeId") Long employeeId);

        /**
         * Busca el último registro Log de un empleado concreto,
         * basándose en el identificador más alto.
         *
         * @param employeeId - Identificador del empleado.
         * @return - Optional con el último Log registrado.
         */
        @Query("SELECT l FROM Log l WHERE l.employee.id = :employeeId ORDER BY l.id DESC")
        Optional<Log> findUltimoLogByEmployeeId(@Param("employeeId") Long employeeId);

    }