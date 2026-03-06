package es.fichafi.entities;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * Clase que representa la entidad Log en el sistema.
 */
@Entity
@Table(name = "LOG")
@Component
public class Log
    {
        /**
         * Identificador único de la Ficha.
         *
         * */
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "secuencia_ficha")
        @SequenceGenerator(name = "secuencia_ficha", sequenceName = "SEQUENCE_FICHA", allocationSize = 1)
        @Column(name="ID_FICHA")
        private Long id;

        // Atributos

        /**
         * Atributo que almacena el agente de usuario (user agent) de la Ficha.
         * Este valor puede ser útil para identificar el dispositivo o navegador desde el cual se accede al sistema.
         */
        @Column(name = "USER_AGENT")
        private String userAgent;

        /**
         * Atributo que almacena la fecha y hora de acceso de la Ficha.
         * Este valor es importante para fines de auditoría, seguimiento de actividad o para identificar patrones de uso.
         */
        @Column(name = "FECHA_HORA")
        private LocalDateTime fechaHora;

        /**
         * Atributo que almacena la dirección IP de la Ficha.
         * Este valor puede ser útil para fines de seguridad, auditoría o para identificar la ubicación desde la cual se accede al sistema.
         */
        @Column(name = "IP")
        private String ip;

        // Relaciones entre otras entities

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "ID_EMPLEADO", nullable = false)
        private Employee employee;

        /**
         * Getter del ID de la Ficha.
         *
         * @return - El ID de la Ficha.
        */
        public Long getId()
            {
                return id;
            }

        /**
         * Setter del ID de la Ficha.
         *
         * @param id - El ID de la Ficha a establecer.
        */
        public void setId(Long id)
            {
                this.id = id;
            }

        // Getters y Setters

        /**
         * Getter del User Agent.
         *
         * @return - El User Agent.
        */
        public String getUserAgent()
            {
                return userAgent;
            }

        /**
         * Setter del User Agent.
         *
         * @param userAgent - El User Agent a establecer.
        */
        public void setUserAgent(String userAgent)
            {
                this.userAgent = userAgent;
            }

        /**
         * Getter de la Fecha y Hora.
         *
         * @return - La Fecha y Hora.
        */
        public LocalDateTime getFechaHora()
            {
                return fechaHora;
            }

        /**
         * Setter de la Fecha y Hora.
         *
         * @param fechaHora - La Fecha y Hora a establecer.
        */
        public void setFechaHora(LocalDateTime fechaHora)
            {
                this.fechaHora = fechaHora;
            }

        /**
         * Getter de la IP.
         *
         * @return - La IP.
        */
        public String getIp()
            {
                return ip;
            }

        /**
         * Setter de la IP.
         *
         * @param ip - La IP a establecer.
        */
        public void setIp(String ip)
            {
                this.ip = ip;
            }

        /**
         *
         * @return - El Empleado a quin le pertenece la Ficha
         */
        public Employee getEmployee()
            {
                return this.employee;
            }

        /**
         * Setter del Empleado de la Fichas
         *
         * @param value
         */
        public void setEmployee(Employee employee)
            {
                this.employee = employee;
            }

        // Constructores

        /**
         * Constructor por defecto de la clase Log.
         * Este constructor es necesario para que JPA pueda crear instancias de la entidad.
         */
        public Log()
            {
                // Constructor vacío
            }

        /**
         * Constructor con parámetros de la clase Log.
         *
         * @param id - El ID de la Ficha.
         * @param userAgent - El User Agent del Log.
         * @param fechaHora - La Fecha y Hora del Log.
         * @param ip - La IP del Log.
         * @param employee - El Empleado al que le corresponde la Ficha
        */
        public Log(Long id, String userAgent, LocalDateTime fechaHora, String ip, Employee employee) 
            {
                this.id = id;
                this.userAgent = userAgent;
                this.fechaHora = fechaHora;
                this.ip = ip;
                this.employee = employee;
            }

    }