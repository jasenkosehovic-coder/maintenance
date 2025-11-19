FROM openjdk:21-jdk-slim
RUN apt-get update -y
WORKDIR /app
COPY ./ComaMaintenance/target/*.jar app.jar
COPY ./ComaMaintenance/src/main/resources/reports/* /app/conf/reports/
RUN addgroup --system spring && adduser --system --ingroup spring spring
RUN chown -R spring:spring /app
USER spring:spring
EXPOSE 8080
ENTRYPOINT [ "sh", "-c", "java -Dspring.profiles.active=dev -jar app.jar" ]