/**** SECCION 1 **** */

function cambiarContenidoElementoHTML(){
   var elemento = document.querySelectorAll(".miclase")[0]; 
   elemento.textContent = "DIV con contenido CAMBIADO";
}

/***** SECCION 2 **** */
var elementoSeccion2 = document.querySelector("img");

function tieneAtributo(){
    document.querySelector('.mensaje').textContent = 
     elementoSeccion2.hasAttribute('src');
}
function obtenerAtributo(){
    document.querySelector('.mensaje').textContent = 
    elementoSeccion2.getAttribute('src');
}
function removerAtributo(){
    elementoSeccion2.removeAttribute('src');
    document.querySelector('.mensaje').textContent = "Atributo eliminado";
}
function configurarAtributo(){
    elementoSeccion2.setAttribute('src','https://picsum.photos/300/100' );
}

/***** SECCION 3 *** */

let elementoSeccion3 = document.querySelector("#div_ejemplo");
function mostrar(){
    elementoSeccion3.classList.replace('ocultar', 'mostrar');
}
function ocultar(){
    elementoSeccion3.classList.replace('mostrar', 'ocultar');
}
function agregarClase(){
    elementoSeccion3.classList.add('cajaroja');
}
function removerClase(){
    if( elementoSeccion3.classList.contains('cajaroja')){
        elementoSeccion3.classList.remove('cajaroja');
    }
}

/****** SECCION 4 ****** */
function cambiarColorBorde(){
    // FORMA 1
    const div = document.querySelectorAll("div .ejemplo")[1];
    //div.setAttribute('style', 'border:2px solid red');

    // FORMA 2
    div.style.border="2px solid red";
    div.style.borderRadius="50%";
}