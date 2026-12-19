FROM eclipse-temurin:21-jre
WORKDIR /app
COPY  target/Expense_Tracker_System-0.0.1-SNAPSHOT.jar moneywise-v1.0.jar
EXPOSE 9090
ENTRYPOINT [ "java", "-jar", "moneywise-v1.0.jar"]