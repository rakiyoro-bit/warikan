# ① 組み立てる：Java 25 と Maven で jar ファイルを作る
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw -q -B -DskipTests package

# ② 動かす：できた jar ファイルだけを使って起動する
FROM eclipse-temurin:25-jre
COPY --from=build /app/target/*.jar /app.jar
CMD ["java", "-jar", "/app.jar"]
