package br.edu.ifce.mn.ads.ifproject.users.infra.repositories;

import br.edu.ifce.mn.ads.ifproject.users.domain.usecases.commands.create.ICreateUser;
import br.edu.ifce.mn.ads.ifproject.users.domain.usecases.commands.update.IUpdateUser;
import br.edu.ifce.mn.ads.ifproject.users.domain.usecases.commands.update_password.IUpdateUserPassword;

import java.util.UUID;

public interface IUserRepository {
    UUID persist(ICreateUser.CreateUserInput input);

    UUID persist(UUID id, IUpdateUser.UpdateUserInput input);

    UUID persist(UUID id, IUpdateUserPassword.UpdateUserPasswordInput input);

    UUID active(UUID id);
}
