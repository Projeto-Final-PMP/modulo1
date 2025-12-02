package projetofinal.mod01.repositories;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import projetofinal.mod01.entity.Pessoa;
import projetofinal.mod01.exceptions.InternalServerException;
import projetofinal.mod01.exceptions.NotFoundException;
import projetofinal.mod01.repositories.adapters.PessoaRepositoryAdapter;
import projetofinal.mod01.repositories.client.PessoaRepositoryWithMongoDB;
import projetofinal.mod01.repositories.orm.PessoaORM;
import projetofinal.mod01.repository.PessoaRepository;



@Repository
public class PessoaRepositoryImple implements PessoaRepository {


    private static final Logger LOG = LoggerFactory.getLogger(PessoaRepositoryImple.class);

    private final PessoaRepositoryWithMongoDB pessoaRepositoryWithMongoDB;
    public PessoaRepositoryImple(PessoaRepositoryWithMongoDB pessoaRepositoryWithMongoDB) {
        this.pessoaRepositoryWithMongoDB = pessoaRepositoryWithMongoDB;
    }


    @Override
    public Pessoa salvar(Pessoa pessoa) {

        try {
            PessoaORM pessoaORM = PessoaRepositoryAdapter.cast(pessoa);
            return PessoaRepositoryAdapter.cast(pessoaRepositoryWithMongoDB.save(pessoaORM));
        } catch(Exception e) {
            LOG.error("erro ao salvar pessoa", e);
            throw new InternalServerException(e);
        }
    }


    @Override
    public List<Pessoa> listarTodos(int pagina) {

        try {
            PageRequest pageRequest = PageRequest.of(pagina, 10);
            return PessoaRepositoryAdapter.cast(pessoaRepositoryWithMongoDB.findAll(pageRequest).getContent());
        } catch(Exception e) {
            LOG.error("erro ao listar pessoas", e);
            throw new InternalServerException(e);
        }    
    }


    @Override
    public Pessoa buscarPorId(String id) {

        PessoaORM pessoaORM = pessoaRepositoryWithMongoDB.findById(id).orElse(null);
        if (pessoaORM == null) {
            LOG.error("Pessoa não encontrada com id: {}", id);
            throw new NotFoundException("Pessoa não encontrada com id: " + id);
        }
        return PessoaRepositoryAdapter.cast(pessoaORM);
    }

    
}


