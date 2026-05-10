package org.example.taskmanager.controller;

import org.example.taskmanager.model.Task;
import org.example.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:taskdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class TaskControllerIntegrationTest {

    @Autowired
    private TaskService taskService;

    @Test
    void testCreateTask() {
        Task task = new Task("Tache creation", "Description de la tache");

        Task savedTask = taskService.saveTask(task);

        assertNotNull(savedTask.getId());
        assertEquals("Tache creation", savedTask.getTitle());
    }

    @Test
    void testGetTask() {
        Task task = createAndSaveTask("Tache recherche", "Description recherche");

        Optional<Task> retrievedTask = taskService.findTaskById(task.getId());

        assertTrue(retrievedTask.isPresent());
        assertEquals(task.getTitle(), retrievedTask.get().getTitle());
    }

    @Test
    void testDeleteTask() {
        Task task = createAndSaveTask("Tache suppression", "Description suppression");

        taskService.deleteTaskById(task.getId());

        Optional<Task> retrievedTask = taskService.findTaskById(task.getId());
        assertFalse(retrievedTask.isPresent());
    }

    private Task createAndSaveTask(String title, String description) {
        Task task = new Task(title, description);
        return taskService.saveTask(task);
    }
}
