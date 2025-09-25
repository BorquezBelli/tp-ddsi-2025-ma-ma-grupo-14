document.getElementById('csvFile').addEventListener('change', function(e) {
    const file = e.target.files[0];
    if (file) {
        previewCSV(file);
    }
});

document.getElementById('importBtn').addEventListener('click', function(e) {
    e.preventDefault();
    
    // Si el botón está en modo "Importar otro archivo", solo resetear
    if (this.innerHTML.includes('Importar otro archivo')) {
        resetForm();
        return;
    }
    
    // Si no, proceder con la importación normal
    importCSV();
});

document.getElementById('importForm').addEventListener('submit', function(e) {
    e.preventDefault();
    importCSV();
});

function previewCSV(file) {
    const reader = new FileReader();
    reader.onload = function(e) {
        const csv = e.target.result;
        const lines = csv.split('\n').slice(0, 6); // Header + 5 rows
        const table = document.getElementById('previewTable');
        const thead = table.querySelector('thead');
        const tbody = table.querySelector('tbody');
        
        thead.innerHTML = '';
        tbody.innerHTML = '';
        
        if (lines.length > 0) {
            // Header
            const headerRow = document.createElement('tr');
            const headers = parseCSVLine(lines[0]);
            headers.forEach(header => {
                const th = document.createElement('th');
                th.textContent = header.trim();
                th.style.maxWidth = '200px';
                th.style.wordWrap = 'break-word';
                headerRow.appendChild(th);
            });
            thead.appendChild(headerRow);
            
            // Data rows
            for (let i = 1; i < lines.length && i <= 3; i++) {
                if (lines[i].trim()) {
                    const row = document.createElement('tr');
                    const cells = parseCSVLine(lines[i]);
                    cells.forEach(cell => {
                        const td = document.createElement('td');
                        td.textContent = cell.trim();
                        td.style.maxWidth = '200px';
                        td.style.wordWrap = 'break-word';
                        td.style.overflow = 'hidden';
                        td.style.textOverflow = 'ellipsis';
                        td.style.whiteSpace = 'nowrap';
                        row.appendChild(td);
                    });
                    tbody.appendChild(row);
                }
            }
            
            document.getElementById('preview').style.display = 'block';
        }
    };
    reader.readAsText(file);
}

// Función para parsear correctamente las líneas CSV considerando comillas
function parseCSVLine(line) {
    const result = [];
    let current = '';
    let inQuotes = false;
    
    for (let i = 0; i < line.length; i++) {
        const char = line[i];
        
        if (char === '"') {
            inQuotes = !inQuotes;
        } else if (char === ',' && !inQuotes) {
            result.push(current);
            current = '';
        } else {
            current += char;
        }
    }
    
    result.push(current);
    return result;
}

function importCSV() {
    const fileInput = document.getElementById('csvFile');
    const file = fileInput.files[0];
    
    if (!file) {
        alert('Por favor seleccione un archivo CSV');
        return;
    }

    const progressContainer = document.getElementById('progressContainer');
    const progressBar = document.getElementById('progressBar');
    const progressText = document.getElementById('progressText');
    const processStatus = document.getElementById('processStatus');
    const importBtn = document.getElementById('importBtn');
    
    // Mostrar progreso
    progressContainer.style.display = 'block';
    importBtn.disabled = true;
    importBtn.innerHTML = '<i class="spinner-border spinner-border-sm me-2"></i> Importando...';

    // Simular procesamiento de archivo grande
    let progress = 0;
    const interval = setInterval(() => {
        progress += Math.random() * 15;
        if (progress > 100) progress = 100;
        
        progressBar.style.width = progress + '%';
        progressText.textContent = Math.round(progress) + '%';
        
        if (progress < 30) {
            processStatus.textContent = 'Leyendo archivo CSV...';
        } else if (progress < 60) {
            processStatus.textContent = 'Validando datos...';
        } else if (progress < 90) {
            processStatus.textContent = 'Insertando registros en la base de datos...';
        } else {
            processStatus.textContent = 'Finalizando importación...';
        }
        
        if (progress >= 100) {
            clearInterval(interval);
            showResults(file);
        }
    }, 200);
}

function showResults(file) {
    const results = document.getElementById('results');
    const resultAlert = document.getElementById('resultAlert');
    const resultList = document.getElementById('resultList');
    const importBtn = document.getElementById('importBtn');
    
    // Simular resultados
    const totalRecords = Math.floor(Math.random() * 15000) + 10000;
    
    resultAlert.className = 'alert alert-success';
    
    resultList.innerHTML = `
        <li><strong>Archivo procesado:</strong> ${file.name}</li>
        <li><strong>Tamaño del archivo:</strong> ${(file.size / 1024 / 1024).toFixed(2)} MB</li>
        <li><strong>Total de registros:</strong> ${totalRecords.toLocaleString()}</li>
        <li><strong>Tiempo de procesamiento:</strong> ${Math.floor(Math.random() * 120) + 30} segundos</li>
    `;
    
    results.style.display = 'block';
    
    // Cambiar botón a "Importar otro archivo"
    importBtn.disabled = false;
    importBtn.innerHTML = '<i class="bi bi-plus-circle"></i> Importar otro archivo';
}

function resetForm() {
    // Limpiar el input de archivo
    document.getElementById('csvFile').value = '';
    
    // Ocultar todas las secciones
    document.getElementById('preview').style.display = 'none';
    document.getElementById('results').style.display = 'none';
    document.getElementById('progressContainer').style.display = 'none';
    
    // Resetear la barra de progreso
    const progressBar = document.getElementById('progressBar');
    const progressText = document.getElementById('progressText');
    const processStatus = document.getElementById('processStatus');
    progressBar.style.width = '0%';
    progressText.textContent = '0%';
    processStatus.textContent = 'Preparando importación...';
    
    // Restaurar botón original
    const importBtn = document.getElementById('importBtn');
    importBtn.innerHTML = '<i class="bi bi-upload"></i> Importar Hechos';
}
