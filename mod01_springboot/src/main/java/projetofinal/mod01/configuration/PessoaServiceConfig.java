package projetofinal.mod01.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import projetofinal.mod01.repository.PessoaRepository;
import projetofinal.mod01.services.PessoaService;



@Configuration
public class PessoaServiceConfig {

    @Bean
    public PessoaService service(PessoaRepository pessoaRepository) {
        return new PessoaService(pessoaRepository);
    }
}

