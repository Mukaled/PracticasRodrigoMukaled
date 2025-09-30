// نفّذ بعد تحميل الصفحة
window.onload = () => {
  const lista = document.getElementById('eventos-lista');
  const modal3d = document.getElementById('detalle3D');
  const contenido3d = document.getElementById('detalle3DContenido');
  const close3d = document.querySelector('.close-btn');
  const btnEdit3d = document.getElementById('editar3D');
  const btnDel3d  = document.getElementById('borrar3D');

  const modalEdit = document.getElementById('editForm');
  const btnGuardar = document.getElementById('guardarCambios');
  const btnCancelar= document.getElementById('cancelarEdit');

  // دالة لإغلاق المودال
  const cerrar3d = () => { modal3d.style.display = 'none'; }
  const cerrarEdit = () => { modalEdit.style.display = 'none'; }

  // فتح النافذة
  close3d.onclick = cerrar3d;
  btnCancelar.onclick = cerrarEdit;
  window.onclick = e => {
    if (e.target === modal3d)  cerrar3d();
    if (e.target === modalEdit) cerrarEdit();
  };

  // جلب كل الأحداث
  fetch('http://localhost:9003/evento/todos')
    .then(r => r.json())
    .then(data => {
      lista.innerHTML = '';
      data.forEach(ev => {
        const li = document.createElement('li');
        li.innerHTML = `
          <div class="content">
            <p class="description">${ev.descripcion}</p>
            <span>${ev.nombre}</span>
          </div>
          <div class="acciones">
            <button class="details-btn"><i class="fas fa-info-circle"></i></button>
            <button class="edit-btn"><i class="fas fa-edit"></i></button>
            <button class="delete-btn"><i class="fas fa-trash-alt"></i></button>
          </div>`;
        // زر التفاصيل
        li.querySelector('.details-btn').onclick = () => {
          contenido3d.innerHTML = `
            <h3>${ev.nombre}</h3>
            <p><strong>Descripción:</strong> ${ev.descripcion}</p>
            <p><strong>Fecha Inicio:</strong> ${ev.fechaInicio}</p>
            <p><strong>Unidad:</strong> ${ev.unidadDuracion} — ${ev.duracion}</p>
            <p><strong>Dirección:</strong> ${ev.direccion}</p>
            <p><strong>Aforo:</strong> ${ev.aforoMaximo}</p>
            <p><strong>Estado:</strong> ${ev.estado}</p>
            <p><strong>Destacado:</strong> ${ev.destacado}</p>
            <p><strong>Precio:</strong> ${ev.precio}</p>
            <p><strong>Tipo ID:</strong> ${ev.tipo.idTipo}</p>
            <p><strong>Fecha Alta:</strong> ${ev.fechaAlta}</p>`;
          modal3d.style.display = 'flex';
        };
        // زر الحذف
        li.querySelector('.delete-btn').onclick = () => {
          if (!confirm('¿Confirma borrar?')) return;
          fetch(`http://localhost:9003/evento/eliminar/${ev.idEvento}`, { method: 'DELETE' })
            .then(r => {
              if (r.ok) {
                alert('Evento eliminado');
                window.location.reload();
              } else {
                alert('Error al borrar');
              }
            });
        };
        // زر التعديل
        li.querySelector('.edit-btn').onclick = () => {
          // نملأ الفورم
          fetch(`http://localhost:9003/evento/uno/${ev.idEvento}`)
            .then(r => r.json())
            .then(eData => {
              document.getElementById('eventoId').value     = eData.idEvento;
              document.getElementById('nombre').value       = eData.nombre;
              document.getElementById('descripcion').value  = eData.descripcion;
              document.getElementById('fechaInicio').value  = eData.fechaInicio;
              document.getElementById('unidadDuracion').value = eData.unidadDuracion;
              document.getElementById('duracion').value     = eData.duracion;
              document.getElementById('direccion').value    = eData.direccion;
              document.getElementById('aforoMaximo').value  = eData.aforoMaximo;
              document.getElementById('estado').value       = eData.estado;
              document.getElementById('destacado').value    = eData.destacado;
              document.getElementById('precio').value       = eData.precio;
              document.getElementById('idTipo').value       = eData.tipo.idTipo;
              document.getElementById('fechaAlta').value    = eData.fechaAlta;
              modalEdit.style.display = 'flex';
            });
        };

        lista.appendChild(li);
      });
    });

  // حفظ التعديلات
  document.getElementById('guardarCambios').onclick = () => {
    const evento = {
      idEvento: +document.getElementById('eventoId').value,
      nombre: document.getElementById('nombre').value,
      descripcion: document.getElementById('descripcion').value,
      fechaInicio: document.getElementById('fechaInicio').value,
      unidadDuracion: document.getElementById('unidadDuracion').value,
      duracion: +document.getElementById('duracion').value,
      direccion: document.getElementById('direccion').value,
      aforoMaximo: +document.getElementById('aforoMaximo').value,
      estado: document.getElementById('estado').value,
      destacado: document.getElementById('destacado').value,
      precio: parseFloat(document.getElementById('precio').value),
      tipo: { idTipo: +document.getElementById('idTipo').value },
      fechaAlta: document.getElementById('fechaAlta').value
    };
    fetch('http://localhost:9003/evento/editar', {
      method: 'PUT',
      headers: { 'Content-Type':'application/json' },
      body: JSON.stringify(evento)
    }).then(r => {
      if (r.ok) {
        alert('Actualizado con éxito');
        document.getElementById('cancelarEdit').click(); // cerrar النافذة
        window.location.reload();
      } else {
        alert('Error al guardar');
      }
    });
  };
};