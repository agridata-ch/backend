FROM amazoncorretto:25-alpine3.24

ENV LANGUAGE='en_US:en'

# CVE-2026-14456, CVE-2026-107494, CVE-2026-124709: ensure patched libcrypto3 and libssl3 version (>=3.5.10-r0).
# CVE-2026-88806, CVE-2026-88807, CVE-2026-94286: ensure patched libx11, libxrender and libxtst versions.
# CVE-2026-140044: ensure patched busybox, busybox-binsh and ssl_client versions (>=1.37.0-r32).
# amazoncorretto:25-alpine3.24 ships vulnerable versions of these packages.
# TODO This line can be removed once a newer amazoncorretto base image includes patched versions.
RUN apk add --no-cache "libcrypto3>=3.5.10-r0" "libssl3>=3.5.10-r0" \
    "libx11>=1.8.14-r0" "libxrender>=0.9.13-r0" "libxtst>=1.2.6-r0" \
    "busybox>=1.37.0-r32" "busybox-binsh>=1.37.0-r32" "ssl_client>=1.37.0-r32"

# We make four distinct layers so if there are application changes the library layers can be re-used
COPY target/quarkus-app/lib/ /deployments/lib/
COPY target/quarkus-app/*.jar /deployments/
COPY target/quarkus-app/app/ /deployments/app/
COPY target/quarkus-app/quarkus/ /deployments/quarkus/

COPY scripts/copy-certificates.sh /deployments/
RUN chmod +x /deployments/copy-certificates.sh \
    && mkdir -p /certs \
    && chown 185:185 /certs

EXPOSE 8060
USER 185
ENV JAVA_OPTS="-Dquarkus.http.host=0.0.0.0 -Djava.util.logging.manager=org.jboss.logmanager.LogManager"
ENV JAVA_APP_JAR="/deployments/quarkus-run.jar"

ENTRYPOINT ["sh", "-c", "/deployments/copy-certificates.sh && java $JAVA_OPTS -jar $JAVA_APP_JAR"]
