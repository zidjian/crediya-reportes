FROM openjdk:17-jdk-alpine
RUN apk add --no-cache curl
VOLUME /tmp
COPY *.jar Reportes.jar
ENV JAVA_OPTS=" -Xshareclasses:name=cacheapp,cacheDir=/cache,nonfatal -XX:+UseContainerSupport -XX:MaxRAMPercentage=70 -Djava.security.egd=file:/dev/./urandom"
# Crear un usuario
RUN addgroup -g 1001 appgroup && adduser -D -u 1001 -G appgroup appuser
# Crear el directorio de logs y dar propiedad a appuser
RUN mkdir -p /build/logs && chown -R appuser:appgroup /build
USER appuser
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS  -jar Reportes.jar" ]
