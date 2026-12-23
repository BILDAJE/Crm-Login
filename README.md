## Para ponerlo en marcha 

Requisitos: Java 25 y MySQL.

Antes de iniciar el proyecto por primera vez, hay que configurar las siguientes
variables de entorno desde la terminal:

```powershell
$env:DB_PASSWORD = 'contraseña_de_mysql'
$env:APP_INITIAL_EMAIL = 'correo@ejemplo.com'
$env:APP_INITIAL_PASSWORD = 'contraseña_elegida'
$env:APP_INITIAL_NOMBRE = 'Nombre'
$env:APP_INITIAL_APELLIDOS = 'Apellidos'
$env:APP_INITIAL_TELEFONO_FIJO = '954123456'
$env:APP_INITIAL_TELEFONO_MOVIL = '612345678'
$env:APP_INITIAL_LOCALIDAD = 'Sevilla'
```

Los valores son de ejemplo para que se carge los datos del alumno, ya que estos no son modificables.
La conexión a MySQL está configurada con el usuario root.

Ejecutar desde la misma terminal:

```powershell
.\mvnw.cmd spring-boot:run
```

Acceder a http://localhost:8080/login utilizando el email y la
contraseña que se ha utilizado anteriormente.