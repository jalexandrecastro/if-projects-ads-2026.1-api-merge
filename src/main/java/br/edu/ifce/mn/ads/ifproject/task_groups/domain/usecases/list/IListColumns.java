package br.edu.ifce.mn.ads.ifproject.task_groups.domain.usecases.list;

import java.util.List;
import java.util.UUID;

public interface IListColumns {

    ListColumnsOutput execute(UUID boardId);

    record ListColumnsOutput(
            List<ColumnItem> columns
    ) {
    }

    record ColumnItem(
            UUID id,
            String name,
            Integer position
    ) {
    }
}
