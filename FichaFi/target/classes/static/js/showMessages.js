//detecta si esta en el modo oscuro o no.
const darkMode = window.matchMedia('(prefers-color-scheme: dark)').matches;

// Estilos globales para SweetAlert2 según el tema.
const swalOptions = 
    {
        customClass: 
            {
                popup: darkMode ? 'swal2-dark' : '',
                confirmButton: 'swal2-confirm-button',
                cancelButton: 'swal2-cancel-button'
            },
        background: darkMode ? '#2e2e2e' : '',
        color: darkMode ? '#f1f1f1' : '',
    };

// Estilos css para modo claro y modo oscuro.
const style = document.createElement('style');
style.innerHTML = 
    `
            .swal2-dark 
                {
                    background: #2e2e2e !important;
                    color: #f1f1f1 !important;
                }
            .swal2-confirm-button 
                {
                    background-color: #4caf50 !important;
                    color: white;
                }
            .swal2-cancel-button 
                {
                    background-color: #f44336 !important;
                    color: white;
                }
        `;
document.head.appendChild(style);

/**
 * Función para convertir saltos de línea \n a <br>, y darle color y formato a los encabezados de enunciados.
 * 
 * @param {string} str - La cadena a formatear.
 * @returns {string} - La cadena formateada.
 */
function AlertFormatting(str) 
    {
        return str
        .replace(/\n/g, '<div style="margin-bottom: 15px;"></div>')
        .replace(/(\d+\))/g, '<span style="font-weight: bold; color: blue;">$1</span>');
    }

/**
 * Muestra un mensaje de ayuda utilizando SweetAlert2.
 *
 * @param {string} title - El título del mensaje.
 * @param {string} message - El contenido del mensaje.
 */
function showSweetAlert(title, message)
    {
        Swal.fire
            (
                {
                    title: title,
                    html: AlertFormatting(message),
                    ...swalOptions,
                    icon: 'info',
                    confirmButtonText: 'Aceptar'
                }
            );
    }    
