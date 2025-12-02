package projetofinal.mod01.repositories.orm;

import java.time.LocalDate;


import org.springframework.data.mongodb.core.mapping.Document;

@Document("pessoas")
public record PessoaORM(

    String id,
    String nome,
    LocalDate dtNascimento,
    boolean ativo
) {
}

