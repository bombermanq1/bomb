# Proyecto Manrique - Movilidad y Accesibilidad

Proyecto web responsive realizado por **Matthew Cano Uribe** para el **Diplomado de IA y Analisis de Datos** de la **Institucion Universitaria ITM**.

La pagina trata sobre las dificultades de movilidad y accesibilidad en la Comuna 3 - Manrique, Medellin. Presenta problemas como andenes deteriorados, rampas insuficientes, obstaculos en el espacio publico y cruces inseguros.

## Objetivo

Crear una pagina web sencilla, clara y responsive que explique la problematica de movilidad en Manrique y muestre una propuesta para reportar problemas del espacio publico.

## Tecnologias utilizadas

- HTML5
- CSS3
- Flexbox
- CSS Grid
- Media Queries
- Transiciones y efectos `:hover`
- Pseudo-elementos `::before` y `::after`
- Animacion con `@keyframes`

## Estructura de carpetas

```text
New project/
|-- index.html
|-- login.html
|-- register.html
|-- contact.html
|-- style.css
|-- README.md
|-- imagenes/
    |-- logo-itm.png
    |-- manrique-la45-operativo-1.jpg
    |-- manrique-la45-operativo-2.jpg
    |-- manrique-la45-operativo-3.jpg
    |-- manrique-la45-operativo-4.jpg
```

## Paginas del proyecto

- `index.html`: pagina principal con informacion del proyecto, problema, propuesta y recomendaciones.
- `login.html`: formulario visual para iniciar sesion.
- `register.html`: formulario visual para registrar usuarios.
- `contact.html`: formulario para simular el reporte de problemas de movilidad.
- `style.css`: archivo externo con todos los estilos del sitio.

## Integracion con Backend Java/Spring Boot

En una version futura, este proyecto podria conectarse con un backend en Java usando Spring Boot. Los formularios podrian enviar datos a endpoints como:

- `POST /api/auth/login`
- `POST /api/users/register`
- `POST /api/reports`
- `GET /api/reports`

Spring Boot se encargaria de recibir la informacion, validarla y guardarla.

## Integracion con Base de Datos

La informacion podria guardarse en una base de datos como MySQL, PostgreSQL o MariaDB. Algunas tablas posibles son:

- `users`: usuarios registrados.
- `mobility_reports`: reportes de movilidad.
- `problem_types`: tipos de problemas.
- `report_status`: estado del reporte.

## Funcionamiento de Login, Register y Contact Us

- Login: muestra como un usuario podria ingresar al sistema.
- Register: muestra como una persona podria crear una cuenta.
- Contact Us: permite simular el reporte de problemas como andenes danados, rampas bloqueadas, obstaculos y cruces inseguros.

Actualmente los formularios son solo visuales porque el proyecto usa unicamente HTML5 y CSS3.

## Posibles mejoras futuras

- Conectar los formularios con Spring Boot.
- Guardar los reportes en una base de datos.
- Agregar mapa interactivo de Manrique.
- Permitir subir fotos como evidencia.
- Crear un panel administrador para revisar reportes.
- Analizar los reportes con herramientas de datos.

## Ejecucion

No necesita instalacion. Solo abre `index.html` en un navegador moderno.
