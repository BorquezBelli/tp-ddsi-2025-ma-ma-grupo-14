const ctx = document.getElementById('chartHechos');

  new Chart(ctx, {
    type: 'bar',
    data: {
      labels: ['Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio'],
      datasets: [{
        label: 'Cantidad de Hechos',
        data: [12, 19, 3, 5, 2, 3],
        borderWidth: 1
      }]
    },
    options: {
        responsive: true,
        maintainAspectRatio: false,
      scales: {
        y: {
          beginAtZero: true
        }
      }
    }
  });

const ctxDoughnut = document.getElementById('chartFuentes');

new Chart(ctxDoughnut, {
    type: 'doughnut',
    data: {
        labels: ['Dinamicas', 'Estaticas', 'MetaMapas'],
        datasets: [{
            label: 'Fuentes',
            data: [10, 15, 8],
            backgroundColor: [
                'rgba(255, 99, 132, 0.6)',
                'rgba(54, 162, 235, 0.6)',
                'rgba(255, 206, 86, 0.6)',
                'rgba(75, 192, 192, 0.6)'
            ],
            borderWidth: 1
        }]
    },
    options: {
        responsive: true,
        maintainAspectRatio: false
    }
});