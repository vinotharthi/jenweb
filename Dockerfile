FROM eclipse-temurin:21
COPY target/jenweb.jar jenweb.jar
CMD ["java","-jar","jenweb.jar"]