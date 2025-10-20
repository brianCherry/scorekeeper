FROM openjdk:8-jdk-alpine
ARG JARFILE
VOLUME /tmp
EXPOSE 8080:8888
RUN ["echo", "Copying file ${JARFILE} to scorekeeper.jar"]
COPY ${JARFILE}  scorekeeper.jar 
ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/scorekeeper.jar"]

