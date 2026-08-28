// Resalta el enlace de navegación correspondiente a la sección actual
document.addEventListener('DOMContentLoaded', function () {
  var path = window.location.pathname;
  document.querySelectorAll('.navbar .nav-link').forEach(function (link) {
    var href = link.getAttribute('href');
    if (href && href !== '/' && path.indexOf(href) === 0) {
      link.classList.add('active');
    }
  });
});
