package br.com.transportadora.controller;

import br.com.transportadora.model.Motorista;
import br.com.transportadora.repository.MotoristaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/motoristas")
public class MotoristaController {

    private final MotoristaRepository repo;

    public MotoristaController(MotoristaRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Motorista criar(@RequestBody Motorista motorista) {
        return repo.save(motorista);
    }

    @GetMapping
    public List<Motorista> listar() {
        return repo.findAll();
    }
}
