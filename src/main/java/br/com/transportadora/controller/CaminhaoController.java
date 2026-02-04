package br.com.transportadora.controller;

import br.com.transportadora.model.Caminhao;
import br.com.transportadora.repository.CaminhaoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/caminhoes")
public class CaminhaoController {

    private final CaminhaoRepository repo;

    public CaminhaoController(CaminhaoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Caminhao criar(@RequestBody Caminhao caminhao) {
        return repo.save(caminhao);
    }

    @GetMapping
    public List<Caminhao> listar() {
        return repo.findAll();
    }
}
