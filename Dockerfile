FROM gradle:6.9.4-jdk8 AS build

WORKDIR /app
COPY . .
RUN chmod +x gradlew && ./gradlew :qeatsbackend:bootJar -x test -x checkstyleMain -x checkstyleTest -x pmdMain -x spotbugsMain --no-daemon

FROM eclipse-temurin:8-jre-focal

RUN apt-get update && apt-get install -y wget gnupg && \
    wget -qO - https://www.mongodb.org/static/pgp/server-6.0.asc | apt-key add - && \
    echo "deb [ arch=amd64,arm64 ] https://repo.mongodb.org/apt/ubuntu focal/mongodb-org/6.0 multiverse" | tee /etc/apt/sources.list.d/mongodb-org-6.0.list && \
    apt-get update && apt-get install -y mongodb-org && \
    apt-get clean && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY --from=build /tmp/external_build/libs/qeatsbackend-v1.jar app.jar
COPY setup_mongo.sh ./

EXPOSE 8081

CMD mkdir -p /data/db && mongod --fork --logpath /var/log/mongod.log --bind_ip 0.0.0.0 && java -jar app.jar
