FROM shuofangsuliaocailiaopeifang-backend:latest AS build
WORKDIR /app
COPY src ./src

RUN set -eux; \
    mkdir -p /tmp/deps /app/classes; \
    cd /tmp/deps; \
    jar xf /app/app.jar BOOT-INF/lib; \
    mv BOOT-INF/lib/*.jar .; \
    rm -rf BOOT-INF; \
    javac --release 17 -encoding UTF-8 -cp "/tmp/deps/*" -d /app/classes $(find /app/src/main/java -name '*.java'); \
    cp -r /app/src/main/resources/. /app/classes/

FROM shuofangsuliaocailiaopeifang-backend:latest
WORKDIR /app
COPY --from=build /app/classes ./classes
COPY --from=build /tmp/deps ./deps
EXPOSE 8080
ENTRYPOINT ["java", "-cp", "/app/classes:/app/deps/*", "com.ruanzhu.uavmonitor.UavMonitorApplication"]
