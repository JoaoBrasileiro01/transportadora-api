package br.com.transportadora.model;

import br.com.transportadora.model.enums.RegiaoDestino;
import br.com.transportadora.model.enums.StatusEntrega;
import br.com.transportadora.model.enums.TipoCarga;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "entregas")
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;

    @Column(precision = 10, scale = 2)
    private BigDecimal valorFrete;

    @Enumerated(EnumType.STRING)
    private TipoCarga tipoCarga;

    @Enumerated(EnumType.STRING)
    private RegiaoDestino regiaoDestino;

    @Enumerated(EnumType.STRING)
    private StatusEntrega status;

    private Boolean seguro;

    private Boolean perigosa;

    // Construtor vazio (obrigatório pro JPA)
    public Entrega() {
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public BigDecimal getValorFrete() {
        return valorFrete;
    }

    public void setValorFrete(BigDecimal valorFrete) {
        this.valorFrete = valorFrete;
    }

    public TipoCarga getTipoCarga() {
        return tipoCarga;
    }

    public void setTipoCarga(TipoCarga tipoCarga) {
        this.tipoCarga = tipoCarga;
    }

    public RegiaoDestino getRegiaoDestino() {
        return regiaoDestino;
    }

    public void setRegiaoDestino(RegiaoDestino regiaoDestino) {
        this.regiaoDestino = regiaoDestino;
    }

    public StatusEntrega getStatus() {
        return status;
    }

    public void setStatus(StatusEntrega status) {
        this.status = status;
    }

    public Boolean getSeguro() {
        return seguro;
    }

    public void setSeguro(Boolean seguro) {
        this.seguro = seguro;
    }

    public Boolean getPerigosa() {
        return perigosa;
    }

    public void setPerigosa(Boolean perigosa) {
        this.perigosa = perigosa;
    }
    @ManyToOne(optional = false)
    private Caminhao caminhao;

    @ManyToOne(optional = false)
    private Motorista motorista;
    public Caminhao getCaminhao() { return caminhao; }
    public void setCaminhao(Caminhao caminhao) { this.caminhao = caminhao; }

    public Motorista getMotorista() { return motorista; }
    public void setMotorista(Motorista motorista) { this.motorista = motorista; }


}
