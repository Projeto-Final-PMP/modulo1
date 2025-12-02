package projetofinal.mod01.controllers.adapters;

import java.util.UUID;

import projetofinal.mod01.controllers.requests.PessoaRequest;
import projetofinal.mod01.controllers.responses.PessoaResponse;
import projetofinal.mod01.entity.Pessoa;

public class PessoaControlerAdapter {
    public static PessoaResponse cast(Pessoa pessoa) {

        return new PessoaResponse(
            pessoa.id(),
            pessoa.nome(),
            pessoa.dtNascimento()
        );
        
    }

    public static Pessoa cast(PessoaRequest pessoaRequest) {

        return new Pessoa(
            UUID.randomUUID().toString(),
            pessoaRequest.nome(),
            pessoaRequest.dataDeNascimento(),
            true
        );

    }

    public static Pessoa cast(PessoaRequest pessoaRequest, String id) {
        return new Pessoa(
            id,
            pessoaRequest.nome(),
            pessoaRequest.dataDeNascimento(),
            true
        );
    }
}
