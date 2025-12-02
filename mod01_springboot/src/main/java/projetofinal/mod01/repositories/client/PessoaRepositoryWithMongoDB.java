package projetofinal.mod01.repositories.client;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import projetofinal.mod01.repositories.orm.PessoaORM;



@Repository
public interface PessoaRepositoryWithMongoDB extends MongoRepository<PessoaORM, String> {

    @Query("{ '_id': ?0, 'ativo': true }")
    Optional<PessoaORM> findById(String id);


    @Query("{ 'ativo': true }")
    Page<PessoaORM> findAll(Pageable pageable);

}

