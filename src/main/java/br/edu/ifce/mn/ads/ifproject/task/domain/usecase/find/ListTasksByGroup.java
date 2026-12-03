package br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find;

import br.edu.ifce.mn.ads.ifproject.task.infra.repositories.ITaskRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class ListTasksByGroup implements IListTasksByGroup {

    private final ITaskRepository taskRepository;

    public ListTasksByGroup(ITaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<TaskItem> execute(UUID taskGroupId) {
        return taskRepository.findActiveByTaskGroupId(taskGroupId)
                .stream()
                .map(TaskItem::new)
                .toList();
    }
}
