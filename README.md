# Task Manager - Tests d'integration

Projet Spring Boot simple pour tester la gestion des taches avec JUnit 5 et Spring Boot Test.

## Technologies

- Java 17
- Spring Boot 3.2.2
- Spring Data JPA
- H2 Database pour les tests
- JUnit 5

## Lancer les tests

```bash
mvn clean test
```

## Structure

```text
src/main/java/org/example/taskmanager
├── model/Task.java
├── repository/TaskRepository.java
├── service/TaskService.java
└── TaskManagerApplication.java

src/test/java/org/example/taskmanager/controller
└── TaskControllerIntegrationTest.java
```

## Remarque

Les tests utilisent H2 en memoire, donc Docker et MySQL ne sont pas necessaires.
