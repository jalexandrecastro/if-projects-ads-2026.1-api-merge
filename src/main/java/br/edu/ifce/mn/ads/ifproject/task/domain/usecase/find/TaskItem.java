package br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find;

import br.edu.ifce.mn.ads.ifproject.task.domain.model.Task;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskItem(
        UUID id,
        UUID taskGroupId,
        UUID creatorId,
        UUID assigneeId,
        String title,
        String description,
        String priority,
        Integer position,
        LocalDateTime dueDate,
        boolean isArchived
) {

    public TaskItem(Task task) {
        this(task.getId(), task.getTaskGroupId(), task.getCreatorId(), task.getAssigneeId(),
                task.getTitle(), task.getDescription(), task.getPriority(), task.getPosition(),
                task.getDueDate(), Boolean.TRUE.equals(task.getIsArchived()));
    }
}
