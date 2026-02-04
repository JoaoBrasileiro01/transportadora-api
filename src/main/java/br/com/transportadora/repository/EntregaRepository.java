package br.com.transportadora.repository;

import br.com.transportadora.model.Entrega;
import br.com.transportadora.model.enums.StatusEntrega;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {

    boolean existsByCaminhaoIdAndStatusIn(Long caminhaoId, List<StatusEntrega> status);
}
