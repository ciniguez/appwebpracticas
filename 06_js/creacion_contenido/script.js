/** SECCION 1*********** */
function recursividad(nodo){
    var arrayNodos = nodo.childNodes;

    arrayNodos.forEach( iterar );
}

function iterar(element){
    console.log("=================");
    console.log("NODO:" + element.nodeName + 
        ", TIPO : ["+ element.nodeType +"] " +
        ", VALOR: ["+ element.nodeValue+"] " +
        ", PADREE: ["+ element.parentNode +"]"
    );

    if(element.hasChildNodes()){
        recursividad(element);
    }
}

/***** SECCION 2 ****** */

function creacionDinamica(){
    // Creamos un nodo de tipo Element
    var parrafo = document.createElement("p");
    // Creo el atributo en el párrafo
    parrafo.setAttribute("id", "miparrafo");

    var texto = document.createTextNode("Esta es una creación dinámica");
    //Añadimos texto en el párrafo
    parrafo.appendChild(texto);
    // Añadir el párrafo al DIV existente
    var divContendor = document.getElementById("contenedor");
    divContendor.appendChild(parrafo);
}
function eliminacionDinamica(){
    var divContendor = document.getElementById("contenedor");
    var parrafo = document.getElementById("miparrafo");
    divContendor.removeChild(parrafo);
}

/**** SECCION 3 *** */
function cargarFichero(){
    // 1. Instanciar el objeto
    var xhttp = new XMLHttpRequest();
    // 2. Configurar la solicitud
    xhttp.open("GET", "ajax_info.txt", true);
    // 3. Asignar la función que responderá al evento cuando lleguen los datos
    xhttp.onreadystatechange = function(){
        if(this.readyState == 4 && this.status == 200){
            document.getElementById("demo").textContent = this.responseText;
        }
    }
    // 4. Enviar la solicitud
    xhttp.send();
}