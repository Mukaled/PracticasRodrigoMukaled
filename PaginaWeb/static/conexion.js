document.addEventListener('DOMContentLoaded', function () {
    const form = document.getElementById("altaEventoForm");

    if (!form) {
        console.error("Formulario 'altaEventoForm' no encontrado.");
        return;
    }

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const submitButton = form.querySelector('button[type="submit"]');
        form.querySelectorAll('input').forEach(input => input.disabled = true);
        submitButton.disabled = true;

        const nombre = document.getElementById("nombre").value.trim();
        const descripcion = document.getElementById("descripcion").value.trim();
        const aforoMaximo = document.getElementById("aforo_maximo").value.trim();
        const estado = document.getElementById("estado").value.trim();
        const precio = document.getElementById("precio").value.trim();
        const idTipo = document.getElementById("tipo").value.trim();

        if (!nombre || !descripcion || !aforoMaximo || !estado || !precio || !idTipo) {
            alert("Todos los campos son obligatorios.");
            form.querySelectorAll('input').forEach(input => input.disabled = false);
            submitButton.disabled = false;
            return;
        }

        const nuevoEvento = {
            nombre: nombre,
            descripcion: descripcion,
            aforoMaximo: parseInt(aforoMaximo),
            estado: estado,
            precio: parseFloat(precio),
            tipo: {
                idTipo: parseInt(idTipo)
            }
        };

        try {
            const response = await fetch("http://localhost:9003/evento/alta", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(nuevoEvento)
            });

            if (response.ok) {
                alert("Evento creado correctamente.");
                form.reset();
                // window.location.href = "CONEXION.html"; // opcional
            } else {
                const errorText = await response.text();
                alert("Error al crear el evento: " + errorText);
            }
        } catch (error) {
            console.error("Error al enviar el evento:", error);
            alert("Hubo un problema al enviar el evento.");
        } finally {
            form.querySelectorAll('input').forEach(input => input.disabled = false);
            submitButton.disabled = false;
        }
    });
});
