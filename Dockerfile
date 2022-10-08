FROM openjdk:11
ADD target/sky-student-1.jar sky-student-1.jar
EXPOSE 8052
ENTRYPOINT ["java","-jar","sky-student-1.jar"]