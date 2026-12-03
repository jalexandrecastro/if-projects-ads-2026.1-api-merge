package br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find;

import br.edu.ifce.mn.ads.ifproject.task.infra.repositories.ITaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Component
public class FindTask implements IFindTask {

    private final ITaskRepository taskRepository;

    public FindTask(ITaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskItem execute(UUID id) {
        return taskRepository.findById(id)
                .map(TaskItem::new)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }
}
