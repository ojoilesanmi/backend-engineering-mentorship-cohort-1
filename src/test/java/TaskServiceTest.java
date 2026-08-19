import com.cohort.taskmanager.model.Task;
import com.cohort.taskmanager.repository.InMemoryTaskRepository;
import com.cohort.taskmanager.repository.TaskRepository;
import com.cohort.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskServiceTest {

    @Test
    void shouldRejectTaskWithEmptyTitle() {
        TaskRepository taskRepository = new InMemoryTaskRepository();
        TaskService taskService = new TaskService(taskRepository);

        Task task = new Task(1L, " ");
        assertThrows(IllegalArgumentException.class, () -> taskService.createTask(task));
    }
}
