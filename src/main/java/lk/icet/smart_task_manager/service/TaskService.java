package lk.icet.smart_task_manager.service;
import lk.icet.smart_task_manager.entity.Task;
import java.util.List;

public interface TaskService {
    List<Task> getAllTasks();
    Task createTask(Task task);
    Task updateTask(Long id, Task task);
    void deleteTask(Long id);
}