# Nivel 2
## Ejercicio CRUD con MySQL
En este segundo proyecto ampliarás la funcionalidad de la aplicación anterior incorporando la gestión de proveedores de fruta (puedes partir de lo que ya tenías en el Nivel 1). Cada registro de fruta deberá estar asociado a un proveedor, lo que le permitirá registrar el origen de cada producto y consultar qué frutas suministra cada empresa.

Este nuevo proyecto utilizará MySQL como base de datos e introducirá una relación entre entidades mediante JPA , concretamente una asociación de tipo @ManyToOne entre Fruity Provider.

### Trabajarás con dos entidades relacionadas:

#### Provider
- Long id  
- String name  
- String country 
#### Fruit
- Long id  
- String name  
- int weightInKilos  
- Provider provider
Tienes que persistir estas entidades en una base de datos MySQL , gestionando la relación con JPA ( @ManyToOne).

#### Endpoints mínimos esperados
Método	Endpoint	Descripción
POST	/providers	Crear proveedor
GET	/providers	Listar proveedores
PUTO	/providers/{id}	Actualizar proveedor
GET	/fruits?providerId={id}	Obtener frutas de un proveedor
DELETE	/providers/{id}	Eliminar proveedor
Además de los nuevos endpoints relacionados con proveedores, es necesario que todos los  endpoints del Nivel 1 sigan funcionando correctamente con la nueva estructura de datos.

## Execution MySQL
- He puesto la dependencia de MySQL y configurado el application.properties
- ahora con la imagen ya descargada y el docker ya estoy connectado al MySQL
- he creado un feature distinto n02.provider y creado ProviderRepository y Provider
- tambièn he refactorizado los tests de FruitController para que sigan funcionando
- he tenido que soluccionar muchas incongruenzas en las pruebas de fruitsController y service
- añadiendo Provider y connectandolos muchos metodos se han roto