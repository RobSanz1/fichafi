package es.fichafi.entities;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * Clase que representa la entidad Company en el sistema.
 */
@Entity
@Table(name = "COMPANY")
@Component
public class Company
    {
        /**
         * Identificador único de la Compañía
         *
         * */
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "secuencia_compania")
        @SequenceGenerator(name = "secuencia_compania", sequenceName = "SEQUENCE_COMPANIA", allocationSize = 1)
        @Column(name="ID_COMPANIA")
        private Long id;

        // Atributos

        /**
         * Nombre de la Compañía.
        */
        @Column(name="NOMBRE_COMPANIA")
        private String nombre;

        /**
         * Dirección de la Compañía.
         */
        @Column(name="DIRECCION_COMPANIA")
        private String direccion;

        /**
         * Teléfono de la Compañía.
         */
        @Column(name="TELEFONO_COMPANIA")
        private String telefono;

        /**
         * Correo electrónico de la Compañía.
         */
        @Column(name="EMAIL_COMPANIA")
        private String email;

        /**
         * CIF de la Compañía.
         */
        @Column(name="CIF_COMPANIA")
        private String cif;

        /**
         * Logo de la Compañía almacenado como un arreglo de bytes (byte[]).
         */
        @Lob
        @Basic(fetch = FetchType.LAZY)
        @Column(name = "LOGO_COMPANIA")
        private byte[] logo;

        /**
         * Sector de la Compañía.
         */
        @Column(name="SECTOR_COMPANIA")
        private String sector;

        /**
        * Horarios de trabajo del Empleado.
        * Se utiliza @ElementCollection para indicar que es una colección de elementos embebidos (WorkTimes).
        */
        @ElementCollection
        @Column(name="HORARIOS_COMPANIA")
        private List<WorkTimes> workTimes;

        // Relaciones entre otras entities

        /**
         * Relación Many-to-Many entre Company y Employee.
         */
        @ManyToMany(mappedBy = "companies")
        private List<Employee> employees;

        // Getters y Setters

        /**
         * Getter del ID de la Compañía.
         *
         * @return - El ID de la Compañía.
        */
        public Long getId()
            {
                return id;
            }

        /**
         * Setter del ID de la Compañía.
         *
         * @param id - El ID de la Compañía a establecer.
        */
        public void setId(Long id)
            {
                this.id = id;
            }

        /**
         * Getter del nombre de la Compañía.
         *
         * @return - El nombre de la Compañía.
        */
        public String getNombre()
            {
                return nombre;
            }

        /**
         * Setter del nombre de la Compañía.
         *
         * @param nombre - El nombre de la Compañía a establecer.
        */
        public void setNombre(String nombre)
            {
                this.nombre = nombre;
            }

        /**
         * Getter de la dirección de la Compañía.
         *
         * @return - La dirección de la Compañía.
        */
        public String getDireccion()
            {
                return direccion;
            }

        /**
         * Setter de la dirección de la Compañía.
         *
         * @param direccion - La dirección de la Compañía a establecer.
        */
        public void setDireccion(String direccion)
            {
                this.direccion = direccion;
            }

        /**
         * Getter del teléfono de la Compañía.
         *
         * @return - El teléfono de la Compañía.
        */
        public String getTelefono()
            {
                return telefono;
            }

        /**
         * Setter del teléfono de la Compañía.
         *
         * @param telefono - El teléfono de la Compañía a establecer.
        */
        public void setTelefono(String telefono)
            {
                this.telefono = telefono;
            }

        /**
         * Getter del correo electrónico de la Compañía.
         *
         * @return - El correo electrónico de la Compañía.
        */
        public String getEmail()
            {
                return email;
            }

        /**
         * Setter del correo electrónico de la Compañía.
         *
         * @param email - El correo electrónico de la Compañía a establecer.
        */
        public void setEmail(String email)
            {
                this.email = email;
            }

        /**
         * Getter del CIF de la Compañía.
         *
         * @return - El CIF de la Compañía.
        */
        public String getCif()
            {
                return cif;
            }

        /**
         * Setter del CIF de la Compañía.
         *
         * @param cif - El CIF de la Compañía a establecer.
        */
        public void setCif(String cif)
            {
                this.cif = cif;
            }

        /**
         * Getter del logo de la Compañía.
         *
         * @return - El logo de la Compañía como un arreglo de bytes (byte[]).
        */
        public byte[] getLogo()
            {
                return logo;
            }

        /**
         * Setter del logo de la Compañía.
         *
         * @param logo - El logo de la Compañía a establecer como un arreglo de bytes (byte[]).
        */
        public void setLogo(byte[] logo)
            {
                this.logo = logo;
            }

        /**
         * Getter del sector de la Compañía.
         *
         * @return - El sector de la Compañía.
        */
        public String getSector()
            {
                return sector;
            }

        /**
         * Setter del sector de la Compañía.
         *
         * @param sector - El sector de la Compañía a establecer.
        */
        public void setSector(String sector)
            {
                this.sector = sector;
            }

        /**
         * Getter de los workTimes de trabajo de la Compañía.
         *
         * @return - La lista de workTimes de trabajo de la Compañía.
         */
        public List<WorkTimes> getHorarios()
            {
                return workTimes;
            }

        /**
         * Setter de los workTimes de trabajo del Empleado.
         *
         * @param workTimes - La lista de workTimes de trabajo del Empleado a establecer.
         */
        public void setHorarios(List<WorkTimes> workTimes)
            {
                this.workTimes = workTimes;
            }

        /**
         * Getter de los empleados asociados a la Compañía.
         *
         * @return - La lista de empleados asociados a la Compañía.
         */
        public List<Employee> getEmployees()
            {
                return employees;
            }

        /**
         * Setter de los empleados asociados a la Compañía.
         *
         * @param employees - La lista de empleados asociados a la Compañía a establecer.
         */
        public void setEmployees(List<Employee> employees)
            {
                this.employees = employees;
            }

        // Constructores

        /**
         * Constructor por defecto de la clase Compañía.
         * Este constructor es necesario para que JPA pueda crear instancias de la entidad.
         */
        public Company()
            {
                // Constructor vacío
            }

        /**
         * Constructor con parámetros para inicializar una Compañía.
         *
         * @param id        - El ID de la Compañía.
         * @param nombre    - El nombre de la Compañía.
         * @param direccion - La dirección de la Compañía.
         * @param telefono  - El teléfono de la Compañía.
         * @param email     - El correo electrónico de la Compañía.
         * @param cif       - El CIF de la Compañía.
         * @param logo      - El logo de la Compañía.
         * @param sector    - El sector de la Compañía.
         * @param workTimes  - La lista de workTimes de trabajo de la Compañía.
         */
        public Company
            (
                Long id,
                String nombre,
                String direccion,
                String telefono,
                String email,
                String cif,
                byte[] logo,
                String sector,
                List<WorkTimes> workTimes
            )
            {
                this.id = id;
                this.nombre = nombre;
                this.direccion = direccion;
                this.telefono = telefono;
                this.email = email;
                this.cif = cif;
                this.logo = logo;
                this.sector = sector;
                this.workTimes = workTimes;
            }
    }