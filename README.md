# Práctica 2: Creación API REST

## 1. Introducción
En esta práctica aplicaremos los conocimientos adquiridos en las clases sobre cómo crear una aplicación API REST.
Usaremos este repositorio para volcar el directorio con el proyecto de esta práctica 2.

## 2. Objetivos
- Introducir al alumnado en el diseño e implementación de un servicio web REST siguiendo el estilo arquitectónico request/response sobre HTTP. 
- Construir una API mínima que permita realizar operaciones CRUD (Create, Read, Update, Delete) sobre un recurso “Carrito”, modelando un caso simplificado de e-commerce.

## 3. Alcance funcional
Se implementará un recurso Carrito que representa el estado de una compra en curso con las siguientes propiedades:

- idCarrito: identificador único del carrito.
- idArticulo: identificador del artículo asociado al carrito.
- descripcion: texto descriptivo del artículo.
- unidades: número de unidades del artículo.
- precioFinal: importe final del carrito (para simplificar, se considera un campo proporcionado/calculado y se devuelve en las respuestas).

`Simplificación:` cada carrito solo puede contener un único producto (no existe lista de líneas).

## 4. Desarrollo de la práctica
### 4.1. Creación de la app MVC
Nos ayudaremos de la plataforma [Spring Initializr](https://start.spring.io/) para generar el esqueleto de la misma con la siguiente configuración:
<div align="center">
    <img src="./screenshots/creacionspringmvc.png" width="300" alt="Captura creación app mvc.">
</div>

Haciendo click sobre el botón *GENERATE* se nos descargará un .zip con el nombre que le hayamos dado y, el cual, podremos extraer y modificar con el entorno [IntelliJ IDEA](https://www.jetbrains.com/es-es/idea/).


<small>*Adjunto una captura de los 3 ficheros importantes que vienen por defecto al generar el esqueleto:*</small>
<div align="center">
    <img src="./screenshots/vistapreviaappmvc.png" width="500" alt="Captura vista previa app mvc.">
</div>

### 4.2. Implementación de propiedades
##### **CREACIÓN CARRITO**
Crearemos un record llamado **`ModeloCarrito`** dentro de la carpeta **java** siguiendo esta ruta:

```
src > main > java > edu.comillas.icai.gitt.pat.spring.practica2
```
Añadimos sus propiedades de esta forma:

```java
package edu.comillas.icai.gitt.pat.spring.practica2;

public record ModeloCarrito(String idCarrito, String idArticulo, String descripcion, Integer unidades, Double precioFinal) {
}
```


<small>*Quedaría algo así:*</small>
<div align="center">
    <img src="./screenshots/modelocarrito.png" width="600" alt="Captura ModeloCarrito.">
</div>

##### **IMPLEMENTACIÓN LÓGICA CARRITO**
Crearemos un clase dentro del mismo directorio llamado **`ControladorRest`** en el cual se encontrará toda la lógica de esta app.
<table border="1" cellpadding="10" cellspacing="0">
  <tr>
    <th>MÉTODO</th>
    <th>RUTA</th>
    <th>CUERPO</th>
    <th>DESCRIPCIÓN</th>
    <th>POSIBLES RESPUESTAS</th>
  </tr>
  <tr>
    <td>POST</td>
    <td>/api/carritos</td>
    <td><pre><code class="language-json">{
  "idCarrito": "{idCarrito}",
  "idArticulo": "{idArticulo}",
  "descripcion": "{descripcion}",
  "unidades": {numero},
  "precioFinal": {numero decimal}
}</code></pre></td>
    <td>Crea un carrito con el idCarrito, idArticulo, descripcion, unidades y precioFinal proporcionado en el cuerpo</td>
    <td><pre><code class="language-json">{
  "idCarrito": "1",
  "idArticulo": "A-001",
  "descripcion": "Ratón inalámbrico",
  "unidades": 2,
  "precioFinal": 19.98
}</code></pre></td>
  </tr>
  <tr>
    <td>GET</td>
    <td>/api/carritos/{idCarrito}</td>
    <td></td>
    <td>Devuelve el carrito indicado con sus valores de idArtiuclo, descripcion, unidades y precioFinal actuales</td>
    <td><pre><code class="language-json">{
  "idCarrito": "1",
  "idArticulo": "A-001",
  "descripcion": "Ratón inalámbrico",
  "unidades": 2,
  "precioFinal": 19.98
}</code></pre></td>
  </tr>
  <tr>
    <td>PUT</td>
    <td>/api/carritos/{idCarrito}/incremento/{incremento}</td>
    <td></td>
    <td>Actualiza las unidades del carrito con el incremento indicado</td>
    <td><pre><code class="language-json">{
  "idCarrito": "1",
  "idArticulo": "A-001",
  "descripcion": "Ratón inalámbrico",
  "unidades": 17,
  "precioFinal": 19.98
}</code></pre></td>
  </tr>
  <tr>
    <td>DELETE</td>
    <td>/api/carritos/borrar/{idCarrito}</td>
    <td></td>
    <td>Elimina el carrito indicado y, junto con el, lo que llevara dentro</td>
    <td>Dato 5</td>
  </tr>
</table>

<small>*Ejemplo de un trozo de código para implementar la lógica POST en IntelliJ:*</small>

```java
@PostMapping("/api/carritos")
    @ResponseStatus(HttpStatus.CREATED)
    public ModeloCarrito crea(@RequestBody ModeloCarrito carritoNuevo) {
        carritos.put(carritoNuevo.idCarrito(), carritoNuevo);
        return carritoNuevo;
    }
```

<small>*Ejemplo para probar la lógica POST en Postman:*</small>
<small>***url: http://localhost:8080/api/carritos***</small>

```json
{
  "idCarrito": "1",
  "idArticulo": "A-001",
  "descripcion": "Ratón inalámbrico",
  "unidades": 2,
  "precioFinal": 19.98
}
```

**El código entero se encuentra en [ControladorRest.java](./practica2/src/main/java/edu/comillas/icai/gitt/pat/spring/practica2/ControladorRest.java).**

##### **TRYs DE LAS OPERACIONES CRUD**
###### *POST*
<img src="./screenshots/post.png" width="500" alt="Captura Post.">

###### *GET*
<img src="./screenshots/get.png" width="500" alt="Captura Get.">

###### *PUT*
<img src="./screenshots/put.png" width="500" alt="Captura Put.">

###### *DELETE*
<img src="./screenshots/delete.png" width="500" alt="Captura Delete.">

## Anexo

### POSTMAN
Traté de exportarlo y me devolvió el fichero: [p2.postman_collection.json](p2.postman_collection.json).