// Al cargar la página…
document.querySelectorAll('.info-btn').forEach(btn => {
    btn.addEventListener('click', e => {
      const member = e.target.closest('.team-member');
      const detailId = member.dataset.detail;
      // Ocultamos todas las secciones detalle
      document.querySelectorAll('.miembro-detalle')
        .forEach(sec => sec.style.display = 'none');
      // Mostramos y hacemos scroll a la sección correspondiente
      const target = document.getElementById(detailId);
      target.style.display = 'block';
      target.scrollIntoView({ behavior: 'smooth', block: 'start' });
    });
  });

  
  // Mostrar botón “↑” al hacer scroll
const btnTop = document.getElementById('btn-top');
window.addEventListener('scroll', () => {
  btnTop.style.display = window.scrollY > 300 ? 'block' : 'none';
});
btnTop.addEventListener('click', () => {
  window.scrollTo({ top: 0, behavior: 'smooth' });
});


// Función para abrir el modal de Iniciar sesión
function openLoginForm() {
  document.getElementById('loginModal').style.display = 'block';
}

// Función para cerrar el modal de Iniciar sesión
function closeLoginForm() {
  document.getElementById('loginModal').style.display = 'none';
}

// Función para abrir el modal de Registrarse
function openRegisterForm() {
  document.getElementById('registerModal').style.display = 'block';
}

// Función para cerrar el modal de Registrarse
function closeRegisterForm() {
  document.getElementById('registerModal').style.display = 'none';
}

// Cerrar el modal si se hace clic fuera de él
window.onclick = function(event) {
  if (event.target === document.getElementById('loginModal')) {
    closeLoginForm();
  }
  if (event.target === document.getElementById('registerModal')) {
    closeRegisterForm();
  }
}
document.addEventListener('DOMContentLoaded', () => {
  // ZONA DE NOTICIAS DEPORTIVAS
  const gridNoticias = document.querySelector('#noticias .noticias-grid');

  fetch('/evento/todos')
    .then(res => res.json())
    .then(eventos => {
      // vaciamos la rejilla
      gridNoticias.innerHTML = '';

      eventos.forEach(evt => {
        // crea la tarjeta para cada evento
        const card = document.createElement('div');
        card.className = 'noticia';
        card.innerHTML = `
          <img src="${evt.imagenUrl || 'fotos/placeholder.png'}" alt="${evt.nombre}">
          <h4>${evt.nombre}</h4>
          <p>${evt.descripcion}</p>
        `;
        gridNoticias.appendChild(card);
      });
    })
    .catch(err => console.error('Error al cargar eventos:', err));
});
fetch(`http://localhost:9003/evento/buscar?deporte=${p.get('deporte')}&ciudad=${p.get('ciudad')}&fecha=${p.get('fecha')}`)
fetch(`http://localhost:9003/evento/todos=${p.get('deporte')}&ciudad=${p.get('ciudad')}&fecha=${p.get('fecha')}`)
