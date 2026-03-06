package es.fichafi.entities;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * Clase que representa a un empleado en la aplicación de fichaje de trabajadores.
 */
@Entity
@Table(name = "EMPLOYEES")
@Component
public class Employee implements UserDetails
    {
        /**
         * Identificador único del Empleado.
         *
         * */
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "secuencia_empleados")
        @SequenceGenerator(name = "secuencia_empleados", sequenceName = "SEQUENCE_EMPLEADOS", allocationSize = 1)
        @Column(name="ID_EMPLEADO")
        private Long id;

        // Atributos principales

        /**
         * Nombre de usuario del Empleado.
         */
        @Column(name="NOMBRE_USUARIO_EMPLEADO")
        private String username;

        /**
         * Contraseña del Empleado.
         */
        @Column(name="CONTRASEÑA_EMPLEADO")
        private String password;

        /**
         * Rol del Empleado.
         * */
        @Column(name="ROL_EMPLEADO")
        private Roles rol;

        // Atributos secundarios

        /**
         * Foto del Empleado almacenada como un arreglo de bytes (byte[]).
         */
        @Lob
        @Basic(fetch = FetchType.LAZY)
        @Column(name = "FOTO_EMPLEADO")
        private byte[] foto;

        /**
         * DNI del Empleado.
         */
        @Column(name="DNI_EMPLEADO")
        private String dni;

        /**
         * Nombre del Empleado.
         */
        @Column(name="NOMBRE_EMPLEADO")
        private String nombre;

        /**
         * Primer apellido del Empleado.
         */
        @Column(name="PRIMER_APELLIDO_EMPLEADO")
        private String primerApellido;

        /**
         * Segundo apellido del Empleado.
         */
        @Column(name="SEGUNDO_APELLIDO_EMPLEADO")
        private String segundoApellido;

        /**
         * Correo electrónico del Empleado.
         */
        @Column(name="EMAIL_EMPLEADO")
        private String email;

        /**
         * Teléfono del Empleado.
         */
        @Column(name="TELEFONO_EMPLEADO")
        private String telefono;

        /**
         * Dirección del Empleado.
         */
        @Column(name="DIRECCION_EMPLEADO")
        private String direccion;

        /**
         * Ciudad del Empleado.
         */
        @Column(name="PAIS_EMPLEADO")
        private String pais;

        /**
         * Asignación del Empleado.
         */
        @Column(name="ASIGNACION_EMPLEADO")
        private String asignacion;

        /**
         * Puesto del Empleado.
         */
        @Column(name="PUESTO_EMPLEADO")
        private String puesto;

        /**
         * Salario del empleado.
         */
        @Column(name = "SUELDO_EMPLEADO")
        private float salario;

        /**
        * Horarios de trabajo del Empleado.
        * Se utiliza @ElementCollection para indicar que es una colección de elementos embebidos (WorkTimes).
        */
        @ElementCollection
        @Column(name="HORARIOS_EMPLEADO")
        private List<WorkTimes> workTimes;

        // Relaciones entre otras entities

        /**
         * Relación Many-to-Many entre Employee y Company.
         */
        @ManyToMany
        @JoinTable
            (
                name = "EMPLOYEE_COMPANY",
                joinColumns = @JoinColumn(name = "ID_EMPLEADO"),
                inverseJoinColumns = @JoinColumn(name = "ID_COMPANIA")
            )
        private List<Company> companies;


        /**
         * Relación OneToMany entre Employee y Log.
         */
        @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Log> logs;

        // Getters y Setters

        /**
         * Getter del ID del Empleado.
         *
         * @return - El ID del Empleado.
        */
        public Long getId()
            {
                return id;
            }

        /**
         * Setter del ID del Empleado.
         *
         * @param id - El ID del Empleado a establecer.
        */
        public void setId(Long id)
            {
                this.id = id;
            }

        /**
         * Getter del nombre de Empleado.
         * (Para que lo reconozca UserDetails, se tiene que llamara username).
         *
         * @return - El nombre de Empleado.
        */
        @Override
        public String getUsername()
            {
                return username;
            }

        /**
         * Setter del nombre de Empleado.
         * (Para que lo reconozca UserDetails, se tiene que llamara username).
         *
         * @param username - El nombre de Empleado a establecer.
        */
        public void setUsername(String username)
            {
                this.username = username;
            }

        /**
         * Getter del rol del Empleado, siendo el enum Roles.
         *
         * @return - El rol del Empleado.
        */
        public Roles getRol()
            {
                return rol;
            }

        /**
         * Setter del rol del Empleado, siendo el enum Roles.
         *
         * @param rol - El rol del Empleado a establecer.
        */
        public void setRol(Roles rol)
            {
                this.rol = rol;
            }

        /**
         * Getter de la contraseña del Empleado.
         * (También se tiene que llamar password para que UserDetails lo reconozca).
         *
         * @return - La contraseña del Empleado.
        */
        @Override
        public String getPassword()
            {
                return password;
            }

        /**
         * Getter de la contraseña del Empleado.
         * (También se tiene que llamar password para que UserDetails lo reconozca).
         *
         * @param password - La contraseña del Empleado a establecer.
        */
        public void setPassword(String password)
            {
                this.password = password;
            }

        /**
         * Getter de la foto del Empleado.
         *
         * @return - La foto del Empleado como un arreglo de bytes (byte[]).
         */
        public byte[] getFoto()
            {
                return foto;
            }

        /**
         * Setter de la foto del Empleado.
         *
         * @param foto - La foto del Empleado a establecer como un arreglo de bytes (byte[]).
         */
        public void setFoto(byte[] foto)
            {
                this.foto = foto;
            }

        /**
         * Getter del DNI del Empleado.
         *
         * @return - El DNI del Empleado.
         */
        public String getDni()
            {
                return dni;
            }

        /**
         * Setter del DNI del Empleado.
         *
         * @param dni - El DNI del Empleado a establecer.
         */
        public void setDni(String dni)
            {
                this.dni = dni;
            }

        /**
         * Getter del Nombre del Empleado.
         *
         * @return - El Nombre del Empleado.
         */
        public String getNombre()
            {
                return nombre;
            }

        /**
         * Setter del Nombre del Empleado.
         *
         * @param nombre - El Nombre del Empleado a establecer.
         */
        public void setNombre(String nombre)
            {
                this.nombre = nombre;
            }

        /**
         * Getter del Primer Apellido del Empleado.
         *
         * @return - El Primer Apellido del Empleado.
         */
        public String getPrimerApellido()
            {
                return primerApellido;
            }

        /**
         * Setter del Primer Apellido del Empleado.
         *
         * @param primerApellido - El Primer Apellido del Empleado a establecer.
         */
        public void setPrimerApellido(String primerApellido)
            {
                this.primerApellido = primerApellido;
            }

        /**
         * Getter del Segundo Apellido del Empleado.
         *
         * @return - El Segundo Apellido del Empleado.
         */
        public String getSegundoApellido()
            {
                return segundoApellido;
            }

        /**
         * Setter del Segundo Apellido del Empleado.
         *
         * @param segundoApellido - El Segundo Apellido del Empleado a establecer.
         */
        public void setSegundoApellido(String segundoApellido)
            {
                this.segundoApellido = segundoApellido;
            }

        /**
         * Getter del Correo Electrónico del Empleado.
         *
         * @return - El Correo Electrónico del Empleado.
         */
        public String getEmail()
            {
                return email;
            }

        /**
         * Setter del Correo Electrónico del Empleado.
         *
         * @param email - El Correo Electrónico del Empleado a establecer.
         */
        public void setEmail(String email)
            {
                this.email = email;
            }

        /**
         * Getter del Teléfono del Empleado.
         *
         * @return - El Teléfono del Empleado.
         */
        public String getTelefono()
            {
                return telefono;
            }

        /**
         * Setter del Teléfono del Empleado.
         *
         * @param telefono - El Teléfono del Empleado a establecer.
         */
        public void setTelefono(String telefono)
            {
                this.telefono = telefono;
            }

        /**
         * Getter de la Dirección del Empleado.
         *
         * @return - La Dirección del Empleado.
         */
        public String getDireccion()
            {
                return direccion;
            }

        /**
         * Setter de la Dirección del Empleado.
         *
         * @param direccion - La Dirección del Empleado a establecer.
         */
        public void setDireccion(String direccion)
            {
                this.direccion = direccion;
            }

        /**
         * Getter del País del Empleado.
         *
         * @return - El País del Empleado.
         */
        public String getPais()
            {
                return pais;
            }

        /**
         * Setter del País del Empleado.
         *
         * @param pais - El País del Empleado a establecer.
         */
        public void setPais(String pais)
            {
                this.pais = pais;
            }

        /**
         * Getter de la asignación del Empleado.
         *
         * @return - La asignación del Empleado.
        */
        public String getAsignacion()
            {
                return asignacion;
            }

        /**
         * Setter de la asignación del Empleado.
         *
         * @param asignacion - La asignación del Empleado a establecer.
        */
        public void setAsignacion(String asignacion)
            {
                this.asignacion = asignacion;
            }

        /**
         * Getter del puesto del Empleado.
         *
         * @return - El puesto del Empleado.
        */
        public String getPuesto()
            {
                return puesto;
            }

        /**
         * Setter del puesto del Empleado.
         *
         * @param puesto - El puesto del Empleado a establecer.
        */
        public void setPuesto(String puesto)
            {
                this.puesto = puesto;
            }

        /**
         * Getter del salario del Empleado
         *
         * @return - El salario del Empleado
         */
        public float getSalario()
            {
                return this.salario;
            }

        /**
         * Setter del salario del Empleado
         *
         * @param salario - Salario del empleado
         */
        public void setSalario(float salario)
            {
                this.salario = salario;
            }

        /**
         * Getter de los workTimes de trabajo del Empleado.
         *
         * @return - La lista de workTimes de trabajo del Empleado.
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
         * Getter de las compañías a las que pertenece el Empleado.
         *
         * @return - La lista de compañías a las que pertenece el Empleado.
         */
        public List<Company> getCompanies()
            {
                return companies;
            }

        /**
         * Setter de las compañías a las que pertenece el Empleado.
         *
         * @param companies - La lista de compañías a las que pertenece el Empleado a establecer.
         */
        public void setCompanies(List<Company> companies)
            {
                this.companies = companies;
            }
        /**
         * Getter de las Fichas que tiene el Empleado.
         *
         * @return - Las Fichas que tiene el Empleado.
         */
        public List<Log> getLogs()
            {
                return this.logs;
            }
        /**
         * Setter de las Fichas que tiene el Empleado
         *
         * @param log - Las Fichas que tiene el Empleado
         */
        public void setLogs(List<Log> log)
            {
                this.logs = log;
            }


        // Constructores

        /**
         * Constructor vacío requerido por JPA.
        */
        public Employee()
            {
                // Constructor vacío
            }

        /**
         * Constructor con parámetros para inicializar un Employee.
         *
         * @param id              - El ID del Empleado.
         * @param username        - El nombre de usuario del Empleado.
         * @param password        - La contraseña del Empleado.
         * @param rol             - El rol del Empleado.
         * @param dni             - El DNI del Empleado.
         * @param foto            - La foto del Empleado.
         * @param nombre          - El nombre del Empleado.
         * @param primerApellido  - El primer apellido del Empleado.
         * @param segundoApellido - El segundo apellido del Empleado.
         * @param email           - El correo electrónico del Empleado.
         * @param telefono        - El teléfono del Empleado.
         * @param direccion       - La dirección del Empleado.
         * @param pais            - El país del Empleado.
         * @param asignacion      - La asignación del Empleado.
         * @param puesto          - El puesto del Empleado.
         * @param sueldo          - El sueldo del Empleado.
         * @param workTimes        - La lista de workTimes de trabajo del Empleado.
         * @param companies       - La lista de compañías a las que pertenece el Empleado.
         */
        public Employee
            (
                    Long id,
                    String username,
                    String password,
                    Roles rol,
                    String dni,
                    byte[] foto,
                    String nombre,
                    String primerApellido,
                    String segundoApellido,
                    String email,
                    String telefono,
                    String direccion,
                    String pais,
                    String asignacion,
                    String puesto,
                    float salario,
                    List<WorkTimes> workTimes,
                    List<Company> companies
            )
            {
                this.id = id;
                this.username = username;
                this.password = password;
                this.rol = rol;
                this.foto = foto;
                this.dni = dni;
                this.nombre = nombre;
                this.primerApellido = primerApellido;
                this.segundoApellido = segundoApellido;
                this.email = email;
                this.telefono = telefono;
                this.direccion = direccion;
                this.pais = pais;
                this.asignacion = asignacion;
                this.puesto = puesto;
                this.salario = salario;
                this.workTimes = workTimes;
                this.companies = companies;
            }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() 
            {
                return AuthorityUtils.createAuthorityList("ROLE_" + rol.name());
            }

    }