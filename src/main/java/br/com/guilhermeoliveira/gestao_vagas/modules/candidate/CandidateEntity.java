package br.com.guilhermeoliveira.gestao_vagas.modules.candidate;

import java.util.UUID;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CandidateEntity {
    private UUID id;
    private String name;

    @NotBlank()
    @Pattern(regexp = "\\S+", message = "O campo não deve conter espaço")
    private String username;

    @Email(message = "O campo deve conter um email valido")
    private String email;

    @Length(min = 10, max = 100, message = "A senha deve conter de 10 a 100 caracteres")
    private String password;
    private String description;
    private String curriculum;


}
