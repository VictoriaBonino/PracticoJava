# Práctico 1 - Taller de Sistemas de Información Java EE

---

## Flujo y capas principales

1. **JSP**: Interfaz web para mostrar información, formularios y resultados al usuario final.

2. **Servlets**: Reciben las peticiones del navegador, procesan los datos básicos y llaman a los servicios correspondientes.

3. **Services / EJBs**: Contienen la lógica de negocio principal de la aplicación y coordinan las operaciones entre la capa web y la de datos.

4. **Repositories / DAO**: Manejan el acceso a la base de datos, realizando consultas, inserciones, actualizaciones y eliminaciones de manera centralizada.

5. **Entities**: Representan las tablas de la base de datos mediante clases Java, definiendo los atributos y relaciones de los datos que la aplicación utiliza.

## Despliegue y ejecución

El proyecto se despliega en un servidor local **WildFly versión 37.0.0**.  

Antes de ejecutar la aplicación, es necesario **verificar que el archivo `.env` esté configurado correctamente**.  

Para compilar y subir el proyecto al servidor, ejecutar los siguientes comandos en la terminal:

```bash
mvn clean install -DskipTests
mvn wildfly:deploy

```

Luego, para validar que los deployments se realizaron correctamente, dirigirse a la siguiente URL en el navegador:

http://localhost:9990/console/index.html#deployments

Desde ahí se puede verificar que la aplicación está desplegada y lista para usar los JSPs desde el front.
