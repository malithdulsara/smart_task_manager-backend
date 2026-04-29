package lk.icet.smart_task_manager.service.impl;

import lk.icet.smart_task_manager.entity.Task;
import lk.icet.smart_task_manager.repository.TaskRepository;
import lk.icet.smart_task_manager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // lk.icet.smart_task_manager.service.impl.TaskServiceImpl.java

    @Override
    public Task updateTask(Long id, Task task) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        // කලින් තිබුණ status එක COMPLETED නම්, ඒක ආපහු PENDING කරන්න දෙන්නේ නැහැ
        if ("COMPLETED".equals(existingTask.getStatus()) && "PENDING".equals(task.getStatus())) {
            throw new RuntimeException("Completed tasks are final and cannot be reopened.");
        }

        existingTask.setTitle(task.getTitle());
        existingTask.setStatus(task.getStatus());
        existingTask.setPriority(task.getPriority());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}