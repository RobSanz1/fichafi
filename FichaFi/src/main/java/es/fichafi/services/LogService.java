package es.fichafi.services;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.fichafi.entities.Log;
import es.fichafi.interfaces.LogInterface;
import es.fichafi.repositories.LogRepository;

/**
 * Servicio para gestionar los Logs (Fichas).
 * Implementa las acciones definidas en la interfaz LogInterface.
 * Se encarga de interactuar con el repositorio LogRepository para realizar operaciones CRUD.
 */
@Service
@Transactional
public class LogService implements LogInterface
    {
        // Repositorios usados :

        private final LogRepository logRepository;

        /**
         * Constructor del servicio de Logs.
         *
         * @param logRepository - Repositorio que gestiona la entidad Log.
         */
        public LogService(LogRepository logRepository)
            {
                this.logRepository = logRepository;
            }

        // ==============================
        // Operaciones CRUD
        // ==============================

        /**
         * Añadir o actualizar un Log.
         * 
         * @param log - El Log a persistir.
         */
        @Override
        public void add(Log log)
            {
                if (log != null)
                    {
                        logRepository.save(log);
                    }
            }

        /**
         * Añadir un Log por su ID (si existe).
         * 
         * @param ID - Identificador del Log.
         */
        @Override
        public void addByID(Long ID)
            {
                logRepository.findById(ID).ifPresent(this::add);
            }

        /**
         * Eliminar un Log.
         * 
         * @param log - El Log a eliminar.
         */
        @Override
        public void remove(Log log)
            {
                if (log != null)
                    {
                        logRepository.delete(log);
                    }
            }

        /**
         * Eliminar un Log por su ID.
         * 
         * @param ID - Identificador del Log.
         */
        @Override
        public void removeByID(Long ID)
            {
                logRepository.findById(ID).ifPresent(this::remove);
            }

        /**
         * Obtener un Log por su ID.
         *
         * @param ID - Identificador del Log.
         * @return - El Log correspondiente o null si no existe.
         */
        @Override
        @Transactional(readOnly = true)
        public Log getByID(Long ID)
            {
                return logRepository.findById(ID).orElse(null);
            }

        /**
         * Obtener todos los Logs.
         *
         * @return - Lista completa de Logs.
         */
        @Override
        @Transactional(readOnly = true)
        public List<Log> getAll()
            {
                return logRepository.findAll();
            }

        // ==============================
        // Búsquedas dinámicas
        // ==============================

        /**
         * Obtener Logs según un atributo y valor.
         *
         * @param atrib - Nombre del atributo.
         * @param value - Valor del atributo.
         * @return - Lista de Logs que cumplen la condición.
         */
        @Override
        @Transactional(readOnly = true)
        public List<Log> getBy(String atrib, String value)
            {
                if (atrib == null || atrib.isEmpty() || value == null || value.isEmpty())
                    {
                        return getAll();
                    }

                switch (atrib.toLowerCase())
                    {
                        case "ip" ->
                            {
                                        return logRepository.findByIp(value);
                            }

                        case "useragent" ->
                            {
                                        return logRepository.findByUserAgent(value);
                            }

                        case "fechahora" ->
                            {
                                try
                                    {
                                        return logRepository.findByFechaHora(LocalDateTime.parse(value));
                                    }
                                catch (Exception e)
                                    {
                                        return Collections.emptyList();
                                    }
                            }

                        case "fechahoraafter" ->
                            {
                                try
                                    {
                                        return logRepository.findByFechaHoraAfter(LocalDateTime.parse(value));
                                    }
                                catch (Exception e)
                                    {
                                        return Collections.emptyList();
                                    }
                            }

                        case "fechahorabefore" ->
                            {
                                        try
                                            {
                                                return logRepository.findByFechaHoraBefore(LocalDateTime.parse(value));
                                            }
                                        catch (Exception e)
                                            {
                                                return Collections.emptyList();
                                            }
                            }

                        case "employee" ->
                            {
                                try
                                    {
                                        return logRepository.findByEmployeeId(Long.valueOf(value));
                                    }
                                catch (NumberFormatException e)
                                    {
                                        return Collections.emptyList();
                                    }
                            }

                        case "ultimolog" ->
                            {
                                try
                                    {
                                        return logRepository.findUltimoLogByEmployeeId(Long.valueOf(value))
                                                .map(Collections::singletonList)
                                                .orElse(Collections.emptyList());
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
    }