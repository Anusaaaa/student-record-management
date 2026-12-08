FROM eclipse-temurin:11-jdk
WORKDIR /app
COPY src ./src
COPY web ./web
RUN javac src/Main.java
EXPOSE 8080
CMD ["java", "-cp", "src", "Main"]
