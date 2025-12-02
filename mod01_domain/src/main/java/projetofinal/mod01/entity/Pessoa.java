package projetofinal.mod01.entity;

import java.time.LocalDate;


public record Pessoa (

        String id,
        String nome,
        LocalDate dtNascimento,
        boolean ativo
) {}
