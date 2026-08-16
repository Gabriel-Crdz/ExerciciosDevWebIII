package edu.ifpr.restaurante.models;

import edu.ifpr.restaurante.enums.CategoriaProduto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_produtos")
@Getter
@Setter
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produto")
    private Long id;

    @NotBlank(message = "Nome obrigatório")
    private String nome;

    @Enumerated(EnumType.STRING)
    private CategoriaProduto categoria;

    private String descricao;

    @NotNull(message = "Preço obrigatório")
    @Positive(message = "O preço deve ser maior que zero")
    private Double preco;

    private Boolean disponivel = true;
}
