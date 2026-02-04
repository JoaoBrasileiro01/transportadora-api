package br.com.transportadora.controller;

import br.com.transportadora.dto.EntregaRequest;
import br.com.transportadora.model.Entrega;
import br.com.transportadora.service.EntregaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.com.transportadora.model.enums.StatusEntrega;

import java.util.List;

@RestController
@RequestMapping("/entregas")
public class EntregaController {

    private final EntregaService entregaService;

    public EntregaController(EntregaService entregaService) {
        this.entregaService = entregaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entrega criar(@RequestBody EntregaRequest request) {
        return entregaService.criar(request);
    }

    @GetMapping
    public List<Entrega> listar() {
        return entregaService.listar();
    }
    @PatchMapping("/{id}/status")
    public Entrega atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusEntrega status
    ) {
        return entregaService.atualizarStatus(id, status);
    }

}
