package edu.ifpr.restaurante.models;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Usuario {

    @NotBlank(message = "Nome obrigatório")
    private String nome;

    private String telefone;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email obrigatório")
    @Column(nullable = false, unique = true)
    private String email;

    @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")
    @Column(nullable = false)
    private String senha;
}
