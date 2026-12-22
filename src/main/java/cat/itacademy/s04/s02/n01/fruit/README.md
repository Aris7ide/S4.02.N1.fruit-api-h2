## Ejercicio CRUD con H2
En este primer nivel desarrollarás una API REST para gestionar el stock de una frutería mediante una aplicación backend construida con Spring Boot.

El objetivo es permitir gestionar las entradas de stock de fruta , registrando para cada una el nombre del producto y su peso en kilos.

Trabajarás con una base de datos SQL en memoria (H2) , muy utilizada en entornos de desarrollo y pruebas por su rapidez y simplicidad de configuración.

### Enunciado técnico
Trabajarás con una entidad llamada Fruit , que tendrá las siguientes propiedades:

#### Fruit
- Long id  
- String name
- int weightInKilos  

Aprovechando la especificación  JPA , deberás persistir esta entidad en una base de datos  H2 , siguiendo la arquitectura  MVC .

Recuerda que JPA se encargará de generar automáticamente la tabla y los valores del ID para cada fruta, utilizando la anotación  @Id junto con  @GeneratedValue.

Organiza el proyecto creando los siguientes packages, según tu package principal:

- cat.itacademy.s04.t02.n01.controllers
- cat.itacademy.s04.t02.n01.model
- cat.itacademy.s04.t02.n01.services
- cat.itacademy.s04.t02.n01.repository
- cat.itacademy.s04.t02.n01.exception

La clase ubicada dentro del package controllers( FruitController , por ejemplo) deberá ser capaz de gestionar las siguientes operaciones a través de endpoints REST:

#### Endpoints esperados
Método	Endpoint	Descripción
- POST	/fruits	Crear fruta
- PUT	/fruits/{id}	Actualizar fruta
- DELETE	/fruits/{id}	Eliminar por id
- GET	/fruits/{id}	Obtener una fruta por id
- GET	/fruits	Obtener todas las frutas

### Importante

Deberás tener en cuenta las buenas prácticas de diseño de las API, utilizando correctamente los códigos de error y las respuestas en caso de invocaciones incorrectas. (Puedes consultar información sobre ResponseEntity).

Deberás evitar exponer directamente las entidades JPA a los controladores, utilizando el patrón DTO para gestionar los datos de entrada y salida, y validándolos con anotaciones de Bean Validation como  @NotBlank,  @NotNull o  @Positive.

Deberás implementar un GlobalExceptionHandler para gestionar las excepciones globalmente en la aplicación. Esto permitirá capturar y tratar errores de forma centralizada, mejorando la robustez y la coherencia en la gestión de las excepciones.

Usando una  IA generativa , deberás crear uno  Dockerfile para el proyecto que permita construir una imagen  optimizada para entornos de producción . El objetivo es entender  línea por línea  cómo se genera una imagen mediante un  multi-stage build  dividido en dos etapas:

Etapa de construcción:  compilar la aplicación y generar el archivo  .jar.
Etapa final:  copiar sólo el  .jar a una imagen ligera para ejecutarlo en producción.

Tendrás que desarrollar el proyecto siguiendo el enfoque  TDD (Test-Driven Development) . Es decir, antes de implementar cada funcionalidad, deberás escribir el test correspondiente que defina su comportamiento esperado. Puedes utilizar:

@SpringBootTest con  MockMvc, o bien librerías como  RestAssured , para probar los endpoints REST.
Mockito para testear los servicios de forma aislada (unit test).

## Execution
- He creado el proyecto con Spring Boot, abierto en IntelliJ y cargado en un repository en GitHub
- tambièn he creado el KanBan con las cosas para hacer
- creada la estructura en carpetas 
- creado la clase Fruit usando @Entity e @Id/@GeneratedValue
- Creado el service, el repository y el controller con todos los metodos necesarios
- Refactorizado todo el Service on DTO
- Hechos todos los tests de FruitService con @ExtendWith(MockitoExtension.class)
- Empezados los tests de Controller con @SpringBootTest y @AutoConfigureMockMvc

## Execution MySQL
- He puesto la dependencia de MySQL y configurado el application.properties
- ahora con la imagen ya descargada y el docker ya estoy connectado al MySQL