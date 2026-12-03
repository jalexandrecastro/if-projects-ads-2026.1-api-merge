package br.edu.ifce.mn.ads.ifproject.task_groups.domain.usecases.list;

import br.edu.ifce.mn.ads.ifproject.task_groups.infra.repositories.ITaskGroupRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ListColumns implements IListColumns {

    private final ITaskGroupRepository repository;

    public ListColumns(ITaskGroupRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListColumnsOutput execute(UUID boardId) {
        return new ListColumnsOutput(repository.findByBoardId(boardId));
    }
}
