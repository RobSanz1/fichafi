// constantes que definen los criterios cumplidos
const regexLongitud = /.{10,}/,
regexEspecial = /[!@#$%^&*()_+\-={}[\]:;]/,
regexMayuscula = /[A-Z]/,
regexNumero = /[0-9]/;

/**
 * Cálculo del procentaje de contraseña correcta.
 * @param {*} password la contraseña a validar.
 * @returns el porcentaje de la contraseña correcta.
*/
function calcularPorcentaje(password) 
    {
        return [regexLongitud, regexEspecial, regexMayuscula, regexNumero]
           .reduce((acc, r) => acc + r.test(password), 0) * 25;
    }

/**
 * Colorea porcentaje del input por criterio cumplido
 * 
 * @param {*} input el campo de la contraseña a colorear 
 * @returns nada, si no se cumple la condicion
 */
function colorearCampoContraseña(input)
    {
        const porcentaje = calcularPorcentaje(input.value.trim());
        const eyeIcon = input.parentElement.querySelector(".eye-icon");
        const darkMode = window.matchMedia?.('(prefers-color-scheme: dark)').matches;

        const fondoFinal = darkMode ? "#2e2e2e" : "white";
        const blancoTransparente = darkMode ? "rgba(46,46,46, 0.8)" : "rgba(255,255,255,0.8)";
        let colorActual = "#FFFFFF", iconClass = "default";

        if (!input.value.trim()) 
            {
                input.style.background = fondoFinal;
                input.style.transition = "background 0.5s ease-in-out";
                if (eyeIcon) 
                    {
                        eyeIcon.className = "eye-icon default";
                        return;
                    }
            }

        const colores = 
            {
                25: { color: darkMode ? "#ff6f47" : "#FF4500", icon: "low" },
                50: { color: darkMode ? "#e6b800" : "#ffc107", icon: "medium" },
                75: { color: darkMode ? "#66bb6a" : "#90ee90", icon: "high" },
                100: { color: "#32cd32", icon: "strong" }
            };

        if (colores[porcentaje]) 
            {
                ({ color: colorActual, icon: iconClass } = colores[porcentaje]);
                if (porcentaje === 100) 
                    {
                        input.style.background = "none";
                    }
            }

        if (porcentaje < 100) 
            {
                input.style.background = `linear-gradient(90deg, ${colorActual} ${porcentaje}%, ${blancoTransparente} ${porcentaje + 10}%, ${fondoFinal} 100%)`;
            }

        input.style.transition = "background 0.5s ease-in-out";
        if (eyeIcon)
            {
                eyeIcon.className = `eye-icon ${iconClass}`;
            } 
    }

/**
 * Función para ver la contraseña haciendo click en el icono del ojo.
 * 
 * @param {*} span la contraseña a mostrar/desmostrar.
 */
function verContrasenna(span) 
    {
        const input = span.parentNode?.querySelector('input'),
        icono = span.querySelector('i');
        if (input && icono)
            {
                const visible = input.type === "text";
                input.type = visible ? "password" : "text";
                icono.classList.toggle("fa-eye");
                icono.classList.toggle("fa-eye-slash");
            }
    }
    
/**
 *  Valida si el usuario es válido o esta dentro de la base de datos.
 * 
 *  @returns si el usuario es válido o esta dentro de la base de datos.
 * */
function validarUsuario()
    {
        const params = new URLSearchParams(window.location.search);
        return window.location.pathname === "/login" && params.get("error") === "true"
            ? 
                (
                    Toastify
                        (
                            {
                                text: "Usuario inválido/inexistente.",
                                duration: 3000,
                                close: true,
                                gravity: "bottom",
                                position: "center",
                                style: { background: "red" },
                                stopOnFocus: true
                            }
                        ).showToast(),
                    window.history.replaceState({}, document.title, window.location.origin + window.location.pathname),
                    true
                )
            : 
                false;
    }

// añade una escucha para ver si da error o no
window.addEventListener("DOMContentLoaded", validarUsuario);

/**
 * Comprueba si el valor ingresado es un DNI, NIE o Pasaporte válido.
 *
 * - Un DNI válido debe tener 8 dígitos numéricos seguidos de una letra.
 * - Un NIE válido debe comenzar con X, Y o Z, seguido de 7 dígitos y una letra.
 * - Un Pasaporte válido puede tener entre 6 y 15 caracteres alfanuméricos.
 *
 * @param {*} doc - El valor a comprobar (DNI, NIE o Pasaporte).
 * @returns {boolean} `true` si es un documento válido, `false` en caso contrario.
 */
function comprobarDNI(doc) 
    {
        doc = doc?.trim()?.toUpperCase();
        if(!doc)
            {
                return true;
            }
        if (doc.length < 6) 
            {
                return false;
            }
        return doc.length === 9
            ? 
                isNaN(doc[0]) 
            ? 
                comprobarNIE(doc) 
            : 
                comprobarDNIValido(doc)
            : 
                /^[A-Z0-9]{6,15}$/.test(doc);
    }


/**
 * Comprueba si un DNI tiene el formato correcto y la letra correspondiente.
 *
 * - Extrae los primeros 8 caracteres como número.
 * - Calcula el módulo 23 del número para obtener la letra correspondiente.
 * - Compara la letra proporcionada con la esperada.
 *
 * @param {*} dni - El DNI a comprobar (formato: 8 dígitos + letra).
 * @returns {boolean} `true` si el formato y la letra son válidos, `false` en caso contrario.
 */    
function comprobarDNIValido(dni) 
    {
        const num = dni.slice(0, 8), letra = dni[8];
        return /^\d{8}$/.test(num) && letra === "TRWAGMYFPDXBNJZSQVHLCKET"[parseInt(num) % 23];
    }

/**
 * Comprueba si un NIE tiene el formato correcto y es válido.
 *
 * - El NIE debe comenzar por X, Y o Z.
 * - Reemplaza la letra inicial por un número equivalente (X=0, Y=1, Z=2).
 * - Reutiliza la validación de DNI con el valor transformado.
 *
 * @param {*} nie - El NIE a comprobar (formato: X/Y/Z + 7 dígitos + letra).
 * @returns {boolean} `true` si el NIE es válido, `false` en caso contrario.
 */    
function comprobarNIE(nie) 
    {
        const [l, n, f] = [nie[0], nie.slice(1, 8), nie[8]];
        return /^[XYZ]$/.test(l) && /^\d{7}$/.test(n) && /^[A-Z]$/.test(f) 
            ?
                comprobarDNIValido({ X: '0', Y: '1', Z: '2' }[l] + n + f)
            : 
                false;
    }

/**
 * Valida el campo de DNI/NIE de un formulario HTML.
 *
 * - Recupera el valor del input con id `dni`.
 * - Comprueba si es válido usando `comprobarDNI`.
 * - Si no es válido, muestra un mensaje de error con detalles sobre el formato.
 *
 * @param event - El evento que dispara la función.
 * @returns {boolean} `true` si es válido, `false` si no lo es.
 */
function validarDNI(event) 
    {
        const dniInput = document.getElementById('dni'), dni = dniInput.value, btn = document.getElementById('submit');
        const valido = comprobarDNI(dni) || dni === "";
        btn.disabled = !valido;
        return valido
            ? 
                (dniInput.style.color = "", true)
            : 
                (mostrarError("El DNI/NIE introducido no es válido.\n\nFormatos válidos:\n- DNI: 8 dígitos seguidos de una letra (Ej: 12345678Z)\n- NIE: X/Y/Z seguido de 7 dígitos y una letra (Ej: X1234567L)\n- Separadores opcionales '-' o '.'", event, dniInput));
    }

/**
 * Valida el campo de teléfono en un formulario HTML.
 *
 * - Recupera el valor del input con id `telefono`.
 * - Comprueba si el número es válido con `validarTelefono`.
 * - Si no es válido, muestra un mensaje de error.
 *
 * @param event - El evento que dispara la función.
 * @returns {boolean} `true` si el número es válido, `false` si no lo es.
 */
function validarTelefono(event)
    {
        const regexTelefono = /^(\+?\d{1,4}[\s\-]?)?(\(?\d{2,4}\)?[\s\-]?)?[\d\s\-]{6,12}$/,
        telefonoInput = document.getElementById('telefono'), telefono = telefonoInput.value, btn = document.getElementById('submit');
        const valido = regexTelefono.test(telefono) || telefono === "";
        btn.disabled = !valido;
        return valido
            ? 
                (telefonoInput.style.color = "", true)
            : 
                (mostrarError("El número de teléfono no es válido. (Ej: +34 912345678)", event, telefonoInput), false);
    }

/**
 * Valida que al menos una casilla (checkbox) con un nombre específico esté seleccionada.
 *
 * - Habilita o deshabilita el botón de envío según la validación.
 * - Muestra un toast con Toastify si no hay selección.
 *
 * @param {string} msg - El mensaje que se mostrará si no hay checkboxes seleccionados.
 * @param {string} name - El atributo `name` que comparten los checkboxes a validar.
 * @param event - El evento que dispara la acción.
 * @returns {boolean} `true` si al menos un checkbox está marcado; de lo contrario, `false`.
 */
function validarCheckboxes(msg, name, event) 
    {
        const checkboxes = document.getElementsByName(name);
        const algunoSeleccionado = Array.from(checkboxes).some(chk => chk.checked);
        if (!algunoSeleccionado) 
            {
                mostrarError(msg, event, checkboxes[0]);
                return false;
            }
        return true;
    }