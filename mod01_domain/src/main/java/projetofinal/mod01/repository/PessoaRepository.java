package projetofinal.mod01.repository;

import java.util.List;

import projetofinal.mod01.entity.Pessoa;

public interface PessoaRepository {

    Pessoa salvar(Pessoa pessoa);
    List<Pessoa> listarTodos(int pagina);
    Pessoa buscarPorId(String id);
}

