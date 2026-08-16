package edu.ifpr.restaurante.models;

import edu.ifpr.restaurante.enums.StatusMesa;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_mesas")
@Getter
@Setter
public class Mesa{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id_mesa")
    private Long id;
    
    @Column(nullable = false)
    private Integer numero;

    @Enumerated(EnumType.STRING) //Vem da enumeração do status da mesa
    private StatusMesa status;
}
