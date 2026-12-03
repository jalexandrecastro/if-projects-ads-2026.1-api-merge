package br.edu.ifce.mn.ads.ifproject.task.infra.repositories;


import br.edu.ifce.mn.ads.ifproject.task.domain.model.Task;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface ITaskRepository extends ListCrudRepository<Task, UUID> {

    Task save(Task task);

    Optional<Task> findById(UUID id);

    List<Task> findByTaskGroupId(UUID TaskGrupId);

    @Query("SELECT * FROM tasks WHERE task_group_id = :taskGroupId AND is_archived = false ORDER BY position")
    List<Task> findActiveByTaskGroupId(@Param("taskGroupId") UUID taskGroupId);

    void deleteById(UUID id);

}
