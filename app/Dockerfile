# Dockerfile
FROM glassfish:4.1.2
WORKDIR /opt/app

# Copy WAR file vào autodeploy
COPY target/myapp.war $GLASSFISH_HOME/glassfish/domains/domain1/autodeploy/

# Copy PostgreSQL JDBC driver
COPY lib/postgresql-42.6.0.jar $GLASSFISH_HOME/glassfish/domains/domain1/lib/

EXPOSE 8080

# Start domain với verbose để thấy log
CMD ["asadmin", "start-domain", "-v"]

