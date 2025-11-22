package com.davidpadaria.padaria.infrastructure.Entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table( name = "lb_produto")

public class Produto {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long id;

    @Column (name = "nome")
    private String nome;

    @Column (name = "preco")
    private Integer preco;

    @Column (name = "quantidade")
    private Integer quantidade;

}
