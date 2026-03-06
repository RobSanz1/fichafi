package es.fichafi.entities;

/**
 * Enumeración que representa los roles disponibles para los Empleados en el sistema.
 *
 * Cada rol tiene un índice asociado que puede utilizarse para lógica interna,
 * comparaciones o almacenamiento.
 */
public enum Roles
    {
        /**
         * Rol de administrador del sistema.
         * Tiene privilegios completos sobre la aplicación.
         */
        ADMIN(1),

        /**
         * Rol de usuario normal del sistema.
         * Tiene acceso limitado según permisos definidos.
         */
        USER(2);

        /**
         * Índice asociado a cada rol.
         * Este valor puede utilizarse como representación numérica del rol.
         */
        private int indice;

        /**
         * Constructor de la enumeración Roles.
         * Asocia un índice entero a cada valor del enum.
         *
         * @param indice - El valor entero que representa el rol.
         */
        Roles(int indice)
            {
                this.indice = indice;
            }

        /**
         * Obtiene el índice asociado a este rol.
         *
         * @return - El índice del rol (1 para ADMIN, 2 para USER).
         */
        public int getIndice()
            {
                return indice;
            }

        /**
         * Establece un nuevo índice para el rol.
         *
         * Nota: Aunque no es común modificar valores en un enum, este método permite hacerlo.
         * Úsese con precaución.
         *
         * @param indice - El nuevo valor entero que representa el rol.
         */
        public void setIndice(int indice)
            {
                this.indice = indice;
            }

        /**
         * Devuelve una representación en cadena del rol.
         *
         * @return - "ADMIN" si el índice es 1, "USER" si es 2, o null en cualquier otro caso.
         */
        @Override
        public String toString()
            {
                return switch (getIndice())
                    {
                        case 1 -> "ADMIN";
                        case 2 -> "USER";
                        default -> null;
                    };
            }
    }