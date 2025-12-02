package projetofinal.mod01.controllers.responses;

import java.time.LocalDate;

public record PessoaResponse(
    String id,
    String nome,
    LocalDate dataDeNascimento
) {
    
}

