# 📸 Grupo 1 — Focus Studio

## Ejecutar en NetBeans con MySQL

1. Descomprimí el proyecto. En NetBeans, seleccioná **File → Open Project** y abrí la carpeta que contiene el archivo **pom.xml**. Configurá Java 21.
2. Iniciá MySQL y reutilizá la base **focus_studio** que ya importaste en Workbench. El proyecto conecta por defecto a localhost:3306 con el usuario root. Si tu servidor o usuario difieren, configurá DB_URL y DB_USER.
3. Configurá **DB_PASSWORD** con tu contraseña de MySQL y reiniciá NetBeans para que la lea. Para entrar al panel configurá también **ADMIN_PASSWORD**. El usuario administrativo predeterminado es **admin** y podés cambiarlo con ADMIN_USER.
4. Ejecutá el proyecto con **F6** o con el objetivo Maven **spring-boot:run**. Abrí [Focus Studio](http://localhost:8081).
5. Para probar una reserva, usá una fecha futura con horarios activos. La base entregada ya contiene la fila 1 de fs_control_reservacion. Si esa fila falta en tu instancia, podés ejecutar database/configuracion_reservaciones.sql.

El respaldo de Workbench tiene sentencias DROP TABLE. Como la base ya está importada, no lo vuelvas a ejecutar para instalar esta versión. La configuración existente de Hibernate, ddl-auto=update, puede añadir las columnas cliente_nombre, cliente_correo y observacion que usa el proyecto actualizado. Los registros anteriores conservan sus valores.

## Probar la internacionalización

- La interfaz empieza en español de Costa Rica. Usá **English** o **Español** en la parte superior. La preferencia se guarda en el navegador.
- Probá el inicio, los servicios, la disponibilidad, el registro, la confirmación y las pantallas administrativas. En una reserva abierta, el cambio de idioma mantiene el servicio, la fecha y la hora de la URL.
- Los nombres y descripciones guardados por el estudio se muestran tal como están en MySQL. Las etiquetas de la interfaz, los estados y los mensajes de la aplicación se resuelven desde messages.properties y messages_en.properties. Los importes conservan la moneda del catálogo.


El proyecto es desarrollado por los siguientes integrantes: 

Nicole Gómez Sánchez,
Cristel Vásquez Campos,
Edwin Clarke Espinoza,
Ashell Reyes Rocha

## 📋 Descripción del proyecto

**Focus Studio** es una aplicación web orientada a la gestión de servicios profesionales de fotografía y video. Su propósito es facilitar a los clientes la consulta de paquetes fotográficos, visualización de portafolios, disponibilidad de horarios y reservación de sesiones.

Además, proporciona herramientas administrativas para gestionar usuarios, servicios, categorías, reservaciones y disponibilidad del fotógrafo.

## 🎯 Objetivo general

Desarrollar una aplicación web funcional para la administración de servicios fotográficos, facilitando la interacción entre clientes, fotógrafos y administradores mediante una plataforma organizada, accesible y eficiente.


## ⚙️ Funcionalidades del sistema


- Visualización y filtrado del portafolio fotográfico.
- Consulta de servicios y paquetes.
- Consulta de fechas y horarios disponibles.
- Registro y gestión de reservaciones.
- Registro e inicio de sesión de usuarios.
- Administración de cuentas de usuarios.
- Gestión de servicios y categorías.
- Administración de disponibilidad del fotógrafo.
- Consulta de estadísticas y actividad del sistema.


## 📌 Estado actual del proyecto — Avance 2

Actualmente, **Focus Studio** se encuentra en su segundo avance de desarrollo.

Para esta entrega, el trabajo se concentra únicamente en las **primeras 10 historias de usuario (HU-01 a HU-10)**, asignadas a Nicole Gómez Sánchez y Cristel Vásquez Campos.

Las historias **HU-11 a HU-20** están contempladas dentro de la planificación general del proyecto, pero su implementación corresponde a etapas posteriores.

Las funcionalidades se considerarán completadas una vez que hayan sido desarrolladas, integradas y probadas correctamente.


## 👩‍💻 Distribución de historias de usuario

### Nicole Gómez Sánchez — HU-01 a HU-05

**Historias correspondientes al Avance 2.**

| ID | Funcionalidad |
|---|---|
| HU-01 | Visualización del portafolio fotográfico |
| HU-02 | Filtrado del portafolio por categorías |
| HU-03 | Consulta de servicios y paquetes |
| HU-04 | Consulta de disponibilidad |
| HU-05 | Reservación de servicios fotográficos |

### Cristel Vásquez Campos — HU-06 a HU-10

**Historias correspondientes al Avance 2.**


| ID | Funcionalidad |
|---|---|
| HU-06 | Confirmación de reservaciones |
| HU-07 | Registro de usuarios |
| HU-08 | Administración de cuentas de usuarios |
| HU-09 | Resumen de actividad del sistema |
| HU-10 | Gestión de categorías de servicios |

## 📅 Historias de usuario para próximas etapas

Las siguientes historias forman parte de la planificación general y no están incluidas en el alcance actual del Avance 2.

### Edwin Clarke Espinoza — HU-11 a HU-15

| ID | Funcionalidad |
|---|---|
| HU-11 | Actualización del estado de reservaciones |
| HU-12 | Inicio de sesión |
| HU-13 | Cancelación de reservaciones |
| HU-14 | Administración de servicios |
| HU-15 | Consulta de información de clientes |

### Ashell Reyes Rocha — HU-16 a HU-20

| ID | Funcionalidad |
|---|---|
| HU-16 | Gestión de servicios y paquetes |
| HU-17 | Administración de disponibilidad |
| HU-18 | Consulta de reservaciones |
| HU-19 | Administración del portafolio |
| HU-20 | Consulta del estado de reservaciones |

## 🗄️ Base de datos

Se utilizará **MySQL** para almacenar y administrar la información relacionada con:

- Usuarios y cuentas.
- Servicios y paquetes fotográficos.
- Categorías de servicios.
- Fotografías del portafolio.
- Reservaciones.
- Disponibilidad de horarios.



## 🚀 Desarrollo del Avance 2

El segundo avance contempla el desarrollo e integración de las primeras 10 historias de usuario.

Las actividades principales incluyen:

1. Desarrollo de las funcionalidades asignadas.
2. Creación de interfaces utilizando Thymeleaf y Bootstrap.
3. Integración de Spring Boot con MySQL.
4. Implementación de operaciones CRUD según los requerimientos.
5. Pruebas de funcionamiento de los módulos desarrollados.
6. Integración de los aportes en la rama principal del repositorio.

**Alcance actual:** HU-01 a HU-10.

**Pendiente para próximas etapas:** HU-11 a HU-20.




**Entrega:** Avance 2

**Historias de usuario del avance:** HU-01 a HU-10

🛠️ Requisitos e instalación

Para ejecutar Focus Studio en un entorno local, se necesitan las siguientes herramientas:

Java JDK 21.

Apache Maven.

MySQL Server.

MySQL Workbench (recomendado).

NetBeans IDE (recomendado).

Configuración de la base de datos

El proyecto utiliza una base de datos MySQL llamada focus_studio.

Iniciar el servidor MySQL.

Configurar las credenciales de conexión en src/main/resources/application.properties o mediante las variables de entorno DB_URL, DB_USER y DB_PASSWORD.

Ejecutar el proyecto para que Hibernate genere o actualice las tablas correspondientes, según la configuración de JPA.

Ejecutar en MySQL Workbench el script database/configuracion_reservaciones.sql, que crea y configura la tabla de control utilizada durante el registro de reservaciones.

Opcionalmente, se puede ejecutar database/horarios_ejemplo.sql para cargar horarios de prueba.

Ejecución de la aplicación

Clonar el repositorio de GitHub.

Abrir el proyecto Maven en NetBeans.

Verificar que MySQL esté funcionando.

Ejecutar el objetivo Maven spring-boot:run.

Abrir el navegador e ingresar a:

http://localhost:8081

Rutas principales

Ruta

Funcionalidad

/portafolio

Visualización del portafolio y filtros por categoría

/servicios

Consulta de servicios fotográficos

/disponibilidad

Consulta de fechas y horarios disponibles

/reservaciones/nueva

Formulario de reservación, con los parámetros del servicio y horario seleccionado

Flujo de reservación

El cliente consulta los servicios fotográficos, selecciona una fecha y un horario disponible y completa el formulario de reservación.

Antes de guardar la reservación, el sistema verifica nuevamente la disponibilidad para evitar conflictos con horarios bloqueados o reservaciones existentes.

Una vez registrada correctamente, el sistema genera un código de confirmación y muestra los detalles de la sesión reservada.


## Integración HU-11 a HU-15

Se incorporaron las siguientes funcionalidades sobre la estructura existente:

- **HU-11:** actualización del estado de las reservaciones desde Administración.
- **HU-12:** inicio de sesión con las cuentas registradas en `fs_usuario` y acceso administrativo separado.
- **HU-13:** consulta y cancelación de las reservaciones propias desde "Mis reservaciones". La reservación guarda nombre y correo de contacto.
- **HU-14:** se conserva el CRUD de servicios que ya existía en el panel administrativo.
- **HU-15:** se conserva la consulta de cuentas de clientes registradas en el sistema.

### Configuración después de integrar

Configurar `DB_PASSWORD` con la contraseña local de MySQL y `ADMIN_PASSWORD` con la contraseña que se utilizará para el administrador. También se pueden colocar esos valores directamente en `application.properties` en el equipo local, sin subir credenciales al repositorio.

La actualización de JPA agrega las columnas `cliente_nombre` y `cliente_correo` a `fs_reservacion`. Las reservaciones antiguas se conservan; las que ya existían no tendrán datos de contacto asociados y no aparecerán en la cuenta de un cliente.

Las cuentas creadas mediante Registro pueden iniciar sesión con su correo y contraseña. Para administrar el sistema se utiliza el usuario configurado en `focus.admin.user` y la contraseña de `focus.admin.password`.
