package br.edu.ifce.mn.ads.ifproject.task.application.controller;

import br.edu.ifce.mn.ads.ifproject.task.domain.model.Task;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.activate.IActivateTask;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.archived.IArchivedTask;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.create.ICreateTask;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find.IFindTask;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find.IListTasksByGroup;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find.TaskItem;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.update.IUpdateTask;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.update.TaskResponse;
import br.edu.ifce.mn.ads.ifproject.task.domain.usecase.update.UpdateTaskRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final ICreateTask createTask;
    private final IUpdateTask updateTask;
    private final IActivateTask activateTask;
    private final IArchivedTask archivedTask;
    private final IFindTask findTask;
    private final IListTasksByGroup listTasksByGroup;

    public TaskController(ICreateTask createTask, IUpdateTask updateTask, IActivateTask activateTask, IArchivedTask archivedTask,
                          IFindTask findTask, IListTasksByGroup listTasksByGroup) {
        this.createTask = createTask;
        this.updateTask = updateTask;
        this.activateTask = activateTask;
        this.archivedTask = archivedTask;
        this.findTask = findTask;
        this.listTasksByGroup = listTasksByGroup;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskItem> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(findTask.execute(id));
    }

    @GetMapping("/task-group/{taskGroupId}")
    public ResponseEntity<List<TaskItem>> listByTaskGroup(@PathVariable UUID taskGroupId) {
        return ResponseEntity.ok(listTasksByGroup.execute(taskGroupId));
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Task request) {
        createTask.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable UUID id) {
        activateTask.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/archived")
    public ResponseEntity<Void> archived(@PathVariable UUID id) {
        archivedTask.execute(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(
            @PathVariable UUID id,
            @RequestBody UpdateTaskRequest request
    ) {
        var response = updateTask.execute(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity.ok("O mapeamento do Controller funcionou!");
    }
}