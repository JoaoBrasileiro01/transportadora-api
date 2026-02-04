package br.com.transportadora.service;

import br.com.transportadora.dto.EntregaRequest;
import br.com.transportadora.model.Caminhao;
import br.com.transportadora.model.Entrega;
import br.com.transportadora.model.Motorista;
import br.com.transportadora.model.enums.StatusEntrega;
import br.com.transportadora.repository.CaminhaoRepository;
import br.com.transportadora.repository.EntregaRepository;
import br.com.transportadora.repository.MotoristaRepository;
import org.springframework.stereotype.Service;
import br.com.transportadora.exception.RegraNegocioException;


import java.util.List;

@Service
public class EntregaService {

    private final EntregaRepository entregaRepository;
    private final CaminhaoRepository caminhaoRepository;
    private final MotoristaRepository motoristaRepository;

    public EntregaService(
            EntregaRepository entregaRepository,
            CaminhaoRepository caminhaoRepository,
            MotoristaRepository motoristaRepository
    ) {
        this.entregaRepository = entregaRepository;
        this.caminhaoRepository = caminhaoRepository;
        this.motoristaRepository = motoristaRepository;
    }

    public Entrega criar(EntregaRequest req) {

        Caminhao caminhao = caminhaoRepository.findById(req.caminhaoId)
                .orElseThrow(() -> new RuntimeException("Caminhão não encontrado"));

        Motorista motorista = motoristaRepository.findById(req.motoristaId)
                .orElseThrow(() -> new RuntimeException("Motorista não encontrado"));

        // REGRA: caminhão não pode ter duas entregas ativas (PENDENTE / EM_TRANSITO)
        List<StatusEntrega> ativos = List.of(StatusEntrega.PENDENTE, StatusEntrega.EM_TRANSITO);

        boolean caminhaoOcupado = entregaRepository.existsByCaminhaoIdAndStatusIn(req.caminhaoId, ativos);

        if (caminhaoOcupado) {
            throw new RegraNegocioException("Este caminhão já está em uma entrega ativa (PENDENTE/EM_TRANSITO).");

        }

        Entrega entrega = new Entrega();
        entrega.setData(req.data);
        entrega.setValorFrete(req.valorFrete);
        entrega.setTipoCarga(req.tipoCarga);
        entrega.setRegiaoDestino(req.regiaoDestino);
        entrega.setStatus(req.status != null ? req.status : StatusEntrega.PENDENTE);
        entrega.setSeguro(req.seguro);
        entrega.setPerigosa(req.perigosa);
        entrega.setCaminhao(caminhao);
        entrega.setMotorista(motorista);

        return entregaRepository.save(entrega);
    }

    public List<Entrega> listar() {
        return entregaRepository.findAll();
    }
    public Entrega atualizarStatus(Long entregaId, StatusEntrega novoStatus) {

        Entrega entrega = entregaRepository.findById(entregaId)
                .orElseThrow(() -> new RuntimeException("Entrega não encontrada"));

        entrega.setStatus(novoStatus);

        return entregaRepository.save(entrega);
    }

}
