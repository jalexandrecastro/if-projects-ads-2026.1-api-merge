package br.edu.ifce.mn.ads.ifproject.task.domain.usecase.find;

import java.util.UUID;

public interface IFindTask {
    TaskItem execute(UUID id);
}
