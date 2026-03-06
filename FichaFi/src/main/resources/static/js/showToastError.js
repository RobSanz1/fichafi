/**
 * Muestra un mensaje emergente (toast) con estilo rojo para alertas.
 *
 * @param {string} msg - El texto que se mostrará en el toast.
 * @param {Event} [event] - El evento que dispara la acción, opcional.
 */
function ToastError(msg, event)
    {
        typeof Toastify === "function"
            ?
        (
            event?.preventDefault && event.preventDefault(),
            Toastify
                (
                    {
                        text: msg,
                        duration: 3000,
                        close: true,
                        gravity: "bottom",
                        position: "center",
                        style: { background: "red" },
                        stopOnFocus: true,
                    }
                ).showToast()
        )
            :
        (
            alert(msg),
            console.warn("Toastify no está definido. Se usó alert() como fallback.")
        );
    }

