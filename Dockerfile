FROM quay.io/wildfly/wildfly:37.0.0.Final-jdk21

ENV WILDFLY_HOME=/opt/jboss/wildfly

USER root
RUN microdnf install -y postgresql && microdnf clean all

# Copiar WAR
COPY target/Practico1.war $WILDFLY_HOME/standalone/deployments/

# Copiar config personalizada de WildFly
COPY wildfly-config/standalone.xml $WILDFLY_HOME/standalone/configuration/standalone.xml

# Copiar modulo de PostgreSQL
COPY wildfly-modules/org/postgresql/main/ $WILDFLY_HOME/modules/system/layers/base/org/postgresql/main/

# Copiar script de espera a la base de datos
COPY wait-for-db.sh $WILDFLY_HOME/wait-for-db.sh
RUN chmod +x $WILDFLY_HOME/wait-for-db.sh

# Exponer puerto 8080
EXPOSE 8080

# Arrancar WildFly solo cuando la base de datos este ready
CMD ["/opt/jboss/wildfly/wait-for-db.sh", "/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0"]