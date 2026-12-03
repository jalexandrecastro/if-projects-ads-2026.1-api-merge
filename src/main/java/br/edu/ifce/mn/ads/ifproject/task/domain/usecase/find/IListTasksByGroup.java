package br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find;

import java.util.List;
import java.util.UUID;

public interface IListTasksByGroup {
    List<TaskItem> execute(UUID taskGroupId);
}
