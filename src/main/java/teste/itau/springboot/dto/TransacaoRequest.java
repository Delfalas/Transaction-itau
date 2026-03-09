package teste.itau.springboot.dto;

import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public class TransacaoRequest {

    @NotNull
    private double valor;

    @NotNull
    private OffsetDateTime dataHora;

    public TransacaoRequest(final double valor,final OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}
