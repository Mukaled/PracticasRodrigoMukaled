// استدعاء البيانات من API
fetch('http://localhost:9003/evento/todos')
  .then(response => response.json()) // تحويل الاستجابة إلى JSON
  .then(data => {
    // data هو المصفوفة التي تحتوي على الأحداث
    const ul = document.getElementById('eventos-lista'); // استبدال بـ id الخاص بقائمة الـ ul

    data.forEach(ev => {
      const url = `detalle.html?nombre=${encodeURIComponent(ev.nombre)}&descripcion=${encodeURIComponent(ev.descripcion)}&fechaInicio=${encodeURIComponent(ev.fechaInicio)}`;
      
      // أضف العنصر إلى القائمة
      ul.innerHTML += `<li><a href="${url}">${ev.nombre} – ${ev.descripcion} – ${ev.fechaInicio}</a></li>`;
    });
  })
  .catch(error => {
    console.error('Error fetching data:', error);
  });

  // استخراج البيانات من الرابط
const params = new URLSearchParams(window.location.search);
const nombre = params.get('nombre');
const descripcion = params.get('descripcion');
const fechaInicio = params.get('fechaInicio');

// عرض البيانات في صفحة التفاصيل
document.getElementById('nombre').textContent = nombre || 'No especificado';
document.getElementById('descripcion').textContent = descripcion || 'No especificado';
document.getElementById('fechaInicio').textContent = fechaInicio || 'No especificado';
