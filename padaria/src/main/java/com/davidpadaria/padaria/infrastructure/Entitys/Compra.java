package com.davidpadaria.padaria.infrastructure.Entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "compra")
public class Compra {
@Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Integer id;

@Column (name = "preco")
    private Integer preco;
@Column(name = "nome")
    private String nome;

}
