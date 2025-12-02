package projetofinal.mod01.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import projetofinal.mod01.controllers.adapters.PessoaControlerAdapter;
import projetofinal.mod01.controllers.requests.PessoaRequest;
import projetofinal.mod01.controllers.responses.PessoaResponse;
import projetofinal.mod01.entity.Pessoa;
import projetofinal.mod01.repository.PessoaRepository;
import projetofinal.mod01.services.PessoaService;



@RestController
public class PessoaController {

    private final PessoaRepository pessoaRepository;
    private final PessoaService pessoaService;

    public PessoaController(PessoaRepository pessoaRepository, PessoaService pessoaService) {

        this.pessoaRepository = pessoaRepository;
        this.pessoaService = pessoaService;
    }


    @GetMapping("/v1/pessoa")
    @ResponseStatus(HttpStatus.OK)
    public List<PessoaResponse> listar(@RequestParam(defaultValue="0") int pagina) {

        List<PessoaResponse> listagem = pessoaRepository.listarTodos(pagina).stream()
                .map(PessoaControlerAdapter::cast)
                .collect(Collectors.toList());
        return listagem;
    }

    @GetMapping("/v1/pessoa/{id}")
    @ResponseStatus(HttpStatus.OK)
    public PessoaResponse buscarPorId(@PathVariable String id) {
        Pessoa pessoa = pessoaRepository.buscarPorId(id);
        return PessoaControlerAdapter.cast(pessoa);
    }


    @PostMapping("/v1/pessoa")
    @ResponseStatus(HttpStatus.CREATED)
    public PessoaResponse criarPessoa(@RequestBody PessoaRequest pessoaRequest) {

        Pessoa pessoa = PessoaControlerAdapter.cast(pessoaRequest);
        return PessoaControlerAdapter.cast(pessoaRepository.salvar(pessoa));
    }


    @PutMapping("/v1/pessoa/{id}")
    @ResponseStatus(HttpStatus.OK)
    public PessoaResponse atualizar(@RequestBody PessoaRequest pessoaRequest, @PathVariable String id) {

        Pessoa pessoa = PessoaControlerAdapter.cast(pessoaRequest, id);
        return PessoaControlerAdapter.cast(pessoaService.atualizar(pessoa));
    }


    @DeleteMapping("/v1/pessoa/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String deletar(@PathVariable String id) {

        pessoaService.deletar(id);
        return "Pessoa deletada com sucesso";
    }
}


