FROM eclipse-temurin:17-jre

COPY target/demo-0.0.1-SNAPSHOT.jar java_test_spring.jar

ENTRYPOINT [ "java" , "-jar" ,"java_test_spring.jar"]
