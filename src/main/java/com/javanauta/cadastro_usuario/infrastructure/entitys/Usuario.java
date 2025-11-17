package com.javanauta.cadastro_usuario.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuario")
@Entity

public class Usuario {

    //gera o ID automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    //Campo do email
    @Column(name = "email", unique = true)
    private String email;

    //Campo do nome
    @Column(name = "nome")
    private String nome;
}
