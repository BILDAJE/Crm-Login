document.addEventListener('DOMContentLoaded', function () {
    var boton = document.getElementById('descargar-cv');

    if (boton) {
        boton.addEventListener('click', descargarCurriculum);
    }
});

/**
 * Genera una copia sin acciones de gestión y la descarga como PDF A4.
 * Los datos ya están renderizados por Thymeleaf, por lo que no consulta MySQL.
 */

function descargarCurriculum() {
    var contenido = document.getElementById('curriculum-pdf-content');

    if (!contenido || typeof html2pdf === 'undefined') {
        return;
    }

    var copia = contenido.cloneNode(true);
    copia.classList.add('pdf-export');
    agregarTitulo(copia);
    limpiarAcciones(copia);
    ajustarColumnasOpcionales(copia);
    prepararTablasPdf(copia);

    prepararFotografiaPdf(copia).then(function () {
        generarPdf(copia);
    });
}

/* Genera el documento después de preparar la copia completa. */

function generarPdf(copia) {

    var contenedorTemporal = document.createElement('div');
    contenedorTemporal.style.position = 'absolute';
    contenedorTemporal.style.left = '0';
    contenedorTemporal.style.right = 'auto';
    contenedorTemporal.style.top = '0';
    contenedorTemporal.style.width = '718px';
    contenedorTemporal.style.margin = '0';
    contenedorTemporal.style.padding = '0';
    contenedorTemporal.style.transform = 'none';
    contenedorTemporal.style.overflow = 'visible';
    contenedorTemporal.style.pointerEvents = 'none';
    contenedorTemporal.appendChild(copia);
    document.body.appendChild(contenedorTemporal);

    var opciones = {
        margin: [8, 8, 8, 8],
        filename: 'curriculum.pdf',
        image: { type: 'jpeg', quality: 0.98 },
        html2canvas: {
            scale: 2,
            useCORS: true,
            x: 0,
            y: 0,
            scrollX: 0,
            scrollY: 0,
            windowWidth: copia.offsetWidth,
            windowHeight: copia.scrollHeight
        },
        jsPDF: { unit: 'mm', format: 'a4', orientation: 'portrait' },
        pagebreak: {
            mode: ['css', 'legacy'],
            avoid: ['.card__heading', 'thead', 'tr']
        }
    };

    html2pdf().set(opciones).from(copia).save().then(function () {
        document.body.removeChild(contenedorTemporal);
    }).catch(function () {
        document.body.removeChild(contenedorTemporal);
    });
}

/*
 * html2canvas puede deformar object-fit. Por eso se sustituye la imagen de la
 * copia por un recorte cuadrado centrado, sin modificar el archivo original.
 */

function prepararFotografiaPdf(copia) {
    var fotografia = copia.querySelector('#foto-guardada');

    if (!fotografia || !fotografia.getAttribute('src')) {
        return Promise.resolve();
    }

    return new Promise(function (resolver) {
        var imagen = new Image();

        imagen.onload = function () {
            var ladoOrigen = Math.min(imagen.naturalWidth, imagen.naturalHeight);
            var origenX = (imagen.naturalWidth - ladoOrigen) / 2;
            var origenY = (imagen.naturalHeight - ladoOrigen) / 2;
            var ladoDestino = 240;
            var lienzo = document.createElement('canvas');
            var contexto = lienzo.getContext('2d');

            lienzo.width = ladoDestino;
            lienzo.height = ladoDestino;
            contexto.drawImage(imagen, origenX, origenY, ladoOrigen, ladoOrigen,
                0, 0, ladoDestino, ladoDestino);
            fotografia.src = lienzo.toDataURL('image/jpeg', 0.95);
            resolver();
        };

        imagen.onerror = function () {
            resolver();
        };
        imagen.src = fotografia.src;
    });
}

/* El título se añade únicamente a la copia temporal, no a la vista web. */

function agregarTitulo(copia) {
    var cabecera = document.createElement('div');
    var titulo = document.createElement('h1');

    cabecera.className = 'pdf-export__title';
    titulo.textContent = 'Currículum Vitae';
    cabecera.appendChild(titulo);
    copia.insertBefore(cabecera, copia.firstChild);
}

/* El PDF no muestra enlaces, formularios ni la columna de acciones. */

function limpiarAcciones(copia) {
    var elementos = copia.querySelectorAll('.card__heading a, .profile-photo form, .upload-error, #foto-vacia');
    var indice;

    for (indice = 0; indice < elementos.length; indice++) {
        elementos[indice].remove();
    }

    var tablas = copia.querySelectorAll('table');
    for (indice = 0; indice < tablas.length; indice++) {
        eliminarColumnaAcciones(tablas[indice]);
    }
}

function eliminarColumnaAcciones(tabla) {
    var cabeceras = tabla.querySelectorAll('thead th');
    var columna = -1;
    var indice;

    for (indice = 0; indice < cabeceras.length; indice++) {
        if (cabeceras[indice].textContent.trim() === 'Acciones') {
            columna = indice;
        }
    }

    if (columna === -1) {
        return;
    }

    var filas = tabla.querySelectorAll('tr');
    for (indice = 0; indice < filas.length; indice++) {
        if (filas[indice].children[columna]) {
            filas[indice].children[columna].remove();
        }
    }
}

/* Oculta Nivel o Información cuando ninguna fila contiene un valor. */

function ajustarColumnasOpcionales(copia) {
    ajustarColumnaOpcional(copia, 'Idiomas');
    ajustarColumnaOpcional(copia, 'Otros datos');
}

function ajustarColumnaOpcional(copia, titulo) {
    var titulos = copia.querySelectorAll('.card h2');
    var indice;

    for (indice = 0; indice < titulos.length; indice++) {
        if (titulos[indice].textContent.trim() === titulo) {
            ocultarSegundaColumnaSiEstaVacia(titulos[indice].closest('.card'));
            return;
        }
    }
}

function ocultarSegundaColumnaSiEstaVacia(tarjeta) {
    if (!tarjeta) {
        return;
    }

    var tabla = tarjeta.querySelector('table');
    var celdas = tabla.querySelectorAll('tbody tr td:nth-child(2)');
    var hayContenido = false;
    var indice;

    for (indice = 0; indice < celdas.length; indice++) {
        if (celdas[indice].textContent.trim() !== '') {
            hayContenido = true;
        }
    }

    if (hayContenido) {
        return;
    }

    var filas = tabla.querySelectorAll('tr');
    for (indice = 0; indice < filas.length; indice++) {
        if (filas[indice].children[1]) {
            filas[indice].children[1].remove();
        }
    }
}

/* Identifica las tablas con años para dar más espacio a las columnas de texto. */

function prepararTablasPdf(copia) {
    var titulos = copia.querySelectorAll('.card h2');
    var indice;
    var texto;
    var tarjeta;
    var tabla;

    for (indice = 0; indice < titulos.length; indice++) {
        texto = titulos[indice].textContent.trim();
        if (texto === 'Formación académica' || texto === 'Experiencia laboral') {
            tarjeta = titulos[indice].closest('.card');
            tabla = tarjeta.querySelector('table');
            tabla.classList.add('pdf-table-dates');
        }
    }
}
