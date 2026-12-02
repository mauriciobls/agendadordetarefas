package com.ldtech.ldtech.infraestructory.entity;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="usuario")
public class Usuario {
    @Id
/*    @GeneratedValue(strategy = GenerationType.IDENTITY)*/
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuario")
    private long id;

    @Column(name = "email", unique = false)
    private String email;

    @Column(name = "nome")
    private String nome;

}
