package br.edu.ifce.mn.ads.ifproject.users.domain.usecases.commands.update;

import java.util.UUID;
import br.edu.ifce.mn.ads.ifproject.users.domain.models.Username;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import org.springframework.validation.annotation.Validated;

@Validated
public interface IUpdateUser {

    UpdateUserOutput execute(UUID id, @Valid UpdateUserInput input);

    record UpdateUserInput(
            @Username String username,
            @Email String email
    ) {
    }

    record UpdateUserOutput(
            UUID id
    ) {
    }
}
