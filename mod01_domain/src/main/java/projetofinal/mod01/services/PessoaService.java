package projetofinal.mod01.services;

import projetofinal.mod01.entity.Pessoa;
import projetofinal.mod01.repository.PessoaRepository;



public class PessoaService {
    
    private final PessoaRepository pessoaRepository;
    public PessoaService(PessoaRepository pessoaRepository) {

        this.pessoaRepository = pessoaRepository;
    }

    
    public Pessoa atualizar(Pessoa pessoa) {

        Pessoa p = pessoaRepository.buscarPorId(pessoa.id());
        Pessoa novaPessoa = new Pessoa(
            p.id(),
            pessoa.nome() != null ? pessoa.nome() : p.nome(),
            pessoa.dtNascimento() != null ? pessoa.dtNascimento() : p.dtNascimento(),
            p.ativo()
        );
        Pessoa pessoaSalva = pessoaRepository.salvar(novaPessoa);
        return pessoaSalva;
    }


    public void deletar(String id) {

        Pessoa p = pessoaRepository.buscarPorId(id);
        Pessoa novaPessoa = new Pessoa(
            p.id(),
            p.nome(),
            p.dtNascimento(),
            false
        );
        pessoaRepository.salvar(novaPessoa);
    }
}


