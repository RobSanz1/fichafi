package es.fichafi.entities;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
/**
 * Clase que representa los workTimes de trabajo (WorkTimes) para los empleados en el sistema.
 */
@Embeddable
public class WorkTimes
    {
        /**
         * Día de la semana para el horario de trabajo.
         */
        @Enumerated(EnumType.STRING)
        private DayOfWeek dia;

        /**
         * Hora de inicio del horario de trabajo.
         */
        private LocalTime horaInicio;

        /**
         * Hora de fin del horario de trabajo.
         */
        private LocalTime horaFin;

        // Getters y Setters

        /**
         * Obtiene el día de la semana para el horario de trabajo.
         *
         * @return - El día de la semana (DayOfWeek) asociado a este horario de trabajo.
         */
        public DayOfWeek getDia()
            {
                return dia;
            }

        /**
         * Establece el día de la semana para el horario de trabajo.
         *
         * @param dia - El día de la semana (DayOfWeek) que se desea asociar a este horario de trabajo.
         */
        public void setDia(DayOfWeek dia)
            {
                this.dia = dia;
            }
        /**
         * Obtiene la hora de inicio del horario de trabajo.
         *
         * @return - La hora de inicio (LocalTime) del horario de trabajo.
         */
        public LocalTime getHoraInicio()
            {
                return horaInicio;
            }

        /**
         * Establece la hora de inicio del horario de trabajo.
         *
         * @param horaInicio - La hora de inicio (LocalTime) que se desea asociar a este horario de trabajo.
         */
        public void setHoraInicio(LocalTime horaInicio)
            {
                this.horaInicio = horaInicio;
            }

        /**
         * Obtiene la hora de fin del horario de trabajo.
         *
         * @return - La hora de fin (LocalTime) del horario de trabajo.
         */
        public LocalTime getHoraFin()
            {
                return horaFin;
            }

        /**
         * Establece la hora de fin del horario de trabajo.
         *
         * @param horaFin - La hora de fin (LocalTime) que se desea asociar a este horario de trabajo.
         */
        public void setHoraFin(LocalTime horaFin)
            {
                this.horaFin = horaFin;
            }

        // Constructores

        /**
         * Constructor por defecto para la clase WorkTimes.
         * Este constructor es necesario para que JPA pueda crear instancias de esta clase al recuperar datos de la base de datos.
         */
        public WorkTimes()
            {
                // Constructor por defecto
            }

        /**
         * Constructor con parámetros para inicializar los workTimes de trabajo.
         *
         * @param dia - El día de la semana para el horario de trabajo.
         * @param horaInicio - La hora de inicio del horario de trabajo.
         * @param horaFin - La hora de fin del horario de trabajo.
         */
        public WorkTimes(DayOfWeek dia, LocalTime horaInicio, LocalTime horaFin)
            {
                this.dia = dia;
                this.horaInicio = horaInicio;
                this.horaFin = horaFin;

                if (horaInicio.isAfter(horaFin))
                    {
                        throw new IllegalArgumentException("La hora de inicio no puede ser posterior a la hora de fin");
                    }
            }

        // Métodos adicionales

        /**
         * Sobrescribe el método hashCode para proporcionar una implementación adecuada basada en los campos de la clase.
         *
         * @return - El código hash calculado a partir de los campos dia, horaInicio y horaFin.
         */
        @Override
        public int hashCode()
            {
                return Objects.hash(dia, horaInicio, horaFin);
            }

        /**
         * Sobrescribe el método equals para comparar dos objetos WorkTimes basándose en sus campos dia, horaInicio y horaFin.
         *
         * @param o - El objeto a comparar con el objeto actual.
         * @return - true si los objetos son iguales (mismo día, hora de inicio y hora de fin), false en caso contrario.
         * */
        @Override
        public boolean equals(Object o)
            {
                if (this == o)
                    {
                        return true;
                    }

                if (!(o instanceof WorkTimes))
                    {
                        return false;
                    }
                WorkTimes that = (WorkTimes) o;

                return dia
                        ==
                    that.dia
                        &&
                    horaInicio.equals(that.horaInicio)
                        &&
                    horaFin.equals(that.horaFin);
            }

    }