package br.com.transportadora.dto;

import br.com.transportadora.model.enums.RegiaoDestino;
import br.com.transportadora.model.enums.StatusEntrega;
import br.com.transportadora.model.enums.TipoCarga;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EntregaRequest {
    public LocalDate data;
    public BigDecimal valorFrete;
    public TipoCarga tipoCarga;
    public RegiaoDestino regiaoDestino;
    public StatusEntrega status;
    public Boolean seguro;
    public Boolean perigosa;

    public Long caminhaoId;
    public Long motoristaId;
}
