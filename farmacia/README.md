## Contexto del negocio
Farmacia que controla sus medicamentos, detalle de cada uno y vencimientos.

## Solución del Sistema
El sistema se encarga de gestionar el inventario de los tipos de medicamentos que 
maneja la Farmacia. No el control de Stock.

## Arquitectura del Sistema
El sistema funciona sobre **Java**, con el gestor de proyectos **Maven** + **JavaFX** (para la interfaz grafica) que 
se sustenta bajo una arquitectura **MVC** + **DAO** + **Repository** e utiliza 
bases de datos relacionales de **Oracle** como proveedor.

Contiene un contenedor **docker-file** llamado "docker-compose.yml" que levanta la base de datos automaticamente.

### Librerias Extras:
Control de bases de datos Oracle: **ojbdc**

## Como ejecutar el programa

### Conexión a la Base de Datos
Docker: 
1. Asegurarse de tener instalado y corriendo docker desktop.
2. Ejecutar el archivo docker-compose.yml para crear la base de datos en Oracle Services.
   - Ruta docker-compose.yml: farmacia/docker-compose.yml
3. Comprobar conexión desde la clase ConexionDB con su metodo de 
prueba main que tambien podra crear o eliminar una tabla
   - Ruta ConexionDB: farmacia/src/main/java/com/sandoval/chacon/farmacia/database/ConexionDB.java
   
