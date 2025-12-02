package projetofinal.mod01.repositories.adapters;

import java.util.List;

import projetofinal.mod01.entity.Pessoa;
import projetofinal.mod01.repositories.orm.PessoaORM;



public class PessoaRepositoryAdapter {
    
    public static PessoaORM cast(Pessoa pessoa) {
        
        return new PessoaORM(
            pessoa.id(),
            pessoa.nome(),
            pessoa.dtNascimento(),
            pessoa.ativo()
        );
    }


    public static Pessoa cast(PessoaORM pessoaORM) {

        return new Pessoa(
            pessoaORM.id(),
            pessoaORM.nome(),
            pessoaORM.dtNascimento(),
            pessoaORM.ativo()
        );

    }


    public static List<Pessoa> cast(List<PessoaORM> lista) {
        
        return lista.stream()
                .map(PessoaRepositoryAdapter::cast)
                .toList();
    }
}

