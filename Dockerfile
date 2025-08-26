# ----- Stage 1: Build -----
#Build step
#base container
#Dùng image Maven (phiên bản 3.9.11, base JDK Amazon Corretto) để build code Java.
FROM maven:3.9.11-amazoncorretto AS build
# create+cd -> folder
#Đặt thư mục làm việc mặc định trong container là /app
WORKDIR /app
# <src> ... <dest>
COPY . .
RUN mvn compile package -DskipTests


# ----- Stage 2: Runtime -----
FROM openjdk:17
WORKDIR /app
COPY --from=build /app/target/springboot103-0.0.1-SNAPSHOT.jar ./account.jar

# ENV SPRING_PROFILES_ACTIVE=test

#Run step : ENTRYPOINT, CMD --- Chạy ứng dụng
#ENTRYPOINT ["sh"] default base on base image
CMD java -jar /app/account.jar
