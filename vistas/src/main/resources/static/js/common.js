/**
 * Inicializa funcionalidades comunes en todas las páginas
 */
function inicializarFuncionesComunes() {
    // Configurar auto-hide para alertas
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });

    // Inicializar tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });
}

// Inicializar funciones comunes cuando se carga el DOM
document.addEventListener('DOMContentLoaded', inicializarFuncionesComunes);