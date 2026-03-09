package teste.itau.springboot.service;

import org.springframework.stereotype.Service;
import teste.itau.springboot.model.Transacao;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class TransacaoService {

    private final Queue<Transacao> transacoes = new ConcurrentLinkedQueue<>();

    public void addTransacao(final Transacao transacao) {
        transacoes.add(transacao);
    }

    public void clearTransacoes() {
        transacoes.clear();
    }

    public DoubleSummaryStatistics getStatistics() {
        OffsetDateTime now = OffsetDateTime.now();
        return transacoes.stream()
                //.filter(t -> t.getDataHora().isAfter(now.minusSeconds(60)))
                .mapToDouble(t -> t.getValor())
                .summaryStatistics();
    }
}
