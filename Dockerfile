FROM openjdk:11
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} alif-apprenant-snapshot.jar
ENTRYPOINT ["java","-jar","alif-apprenant-snapshot.jar"]
EXPOSE 8082