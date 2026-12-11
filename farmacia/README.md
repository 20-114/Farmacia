## Contexto del negocio:
Farmacia que controla sus medicamentos, detalle de cada uno y vencimientos.

### Cada medicamento (SuperClase abstract) contiene los campos:
 - id (Long)
 - requiereReceta (Boolean)
 - descripcion (String)
 - anioVencimiento (Int)
 - precio (Double)
 - vencimiento -> generado mediante metodo [Vencido, Por vencer, Vigente]
 
Ruta: farmacia/src/main/java/com/sandoval/chacon/farmacia/model/Medicamento.java

### Los Comprimidos (ClaseHija) contienen los siguientes campos:
 -  esRecubierto (Boolean)
 -  tipoComprimido (String) [Analgésico, Antibiótico, Antihistamínico]

Ruta: farmacia/src/main/java/com/sandoval/chacon/farmacia/model/Comprimido.java

### Los Jarabes (ClaseHija) contienen los siguientes campos:
 -  esPediatrico (Boolean)
 -  sabor (String) [Frutilla, Naranja, Cereza]

Ruta: farmacia/src/main/java/com/sandoval/chacon/farmacia/model/Jarabe.java

### Los Inyectable (ClaseHija) contienen los siguientes campos:
 - viaAdministracion (String)
 - requiereRefrigeracion (Boolean)
 - ampollasPorCaja (int)
 - volumenMl (Double)

Ruta: farmacia/src/main/java/com/sandoval/chacon/farmacia/model/Inyectable.java


## Solución del Sistema:
El sistema se encarga de gestionar el inventario de los tipos de medicamentos que 
maneja la Farmacia. No el control de Stock.

## Arquitectura del Sistema:
El sistema funciona sobre **Java** en Intellij IDEA como IDE, con el gestor de proyectos **Maven** + **JavaFX** (para la interfaz grafica) que 
se sustenta bajo una arquitectura **MVC** + **DAO** + **Repository** e utiliza 
bases de datos relacionales de **Oracle** como proveedor.

Contiene un contenedor **docker-file** llamado "docker-compose.yml" que levanta la base de datos automaticamente.

#### Librerias Extras:
Control de bases de datos Oracle: **ojbdc**

## Como ejecutar el programa:

### Conexión a la Base de Datos

#### Docker: 
1. Asegurarse de tener instalado y corriendo docker desktop.
2. Ejecutar el archivo docker-compose.yml para crear la base de datos en Oracle Services 
(lo puedes hacer desde un IDE como VSCode o el mismo Intelij IDEA).
   - Ruta docker-compose.yml: farmacia/docker-compose.yml
3. Comprobar conexión desde la clase ConexionDB con su metodo de 
prueba main que tambien podra crear o eliminar una tabla con los metodos correspondientes.
   - Ruta ConexionDB: farmacia/src/main/java/com/sandoval/chacon/farmacia/database/ConexionDB.java
   - En caso de exito la consola imprimira un mensaje de "Exito al conectar" y "Error al conectar: [ERROR]" en 
   caso de fracaso.
#### ConexionDB:
La clase ConexionDB contiene todas las credenciales para iniciar sesión en 
la base de datos de Oracle (atributos URL, USER, PASS) desde el metodo **obtenerConexion()**, en 
el puerto 1521.

### Posibles Errores de conexión a la DB
1. **ORA-12514**: 
   1. La base de datos "FREEPDB1" aun no se encuentra abierta.
      - Es posible que tengas que esperar almenos 1 minuto luego de ejecutar el contenedor de docker
            para intentar conectarte.
   2. El puerto al que se intenta conectar no corresponde al de la DB.
      - Verifica que el puerto en la URL de la clase ConexionDB coincida con el
      puerto que selecciona el docker-file: 
        * "ports: -"[puerto a revisar]:1521"
2. **ORA-01017**:
   1. El usuario o la contraseña en la clase ConcexionDB fueron rechazados.
      - Verifica el PASS en la clase ConexionDB coincida con el campo "ORACLE_PWD:" en el docker-file.
      - Verifica que USER en la clase ConexionDB contenga "system" como valor.
        

## Ejecución del Sistema:
Al verificar que la conexión a la base de datos fue exitosa el sistema se debe correr desde la 
clase Launcher.