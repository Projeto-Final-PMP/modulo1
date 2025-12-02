package projetofinal.mod01.controllers.requests;

import java.time.LocalDate;

public record PessoaRequest(
    String nome,
    LocalDate dataDeNascimento
) {}
