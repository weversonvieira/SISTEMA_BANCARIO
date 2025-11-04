package br.edu.infnet.weversonapi.model.domain.service;

import br.edu.infnet.weversonapi.interfaces.CrudService;
import br.edu.infnet.weversonapi.model.domain.Conta;
import br.edu.infnet.weversonapi.model.domain.ContaCorrente;
import br.edu.infnet.weversonapi.model.domain.Transacao;
import br.edu.infnet.weversonapi.repository.ContaRepository;
import br.edu.infnet.weversonapi.repository.TransacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TransacaoService {

    private final ContaRepository contaRepository;
    private final TransacaoRepository transacaoRepository;

    public TransacaoService(ContaRepository contaRepository, TransacaoRepository transacaoRepository) {
        this.contaRepository = contaRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Transactional
    public Transacao transferir(Integer idOrigem, Integer idDestino, double valor) {
        ContaCorrente origem = contaRepository.findById(idOrigem)
                .orElseThrow(() -> new RuntimeException("Conta origem não encontrada"));
        ContaCorrente destino = contaRepository.findById(idDestino)
                .orElseThrow(() -> new RuntimeException("Conta destino não encontrada"));

        if (!origem.sacar(valor)) {
            throw new RuntimeException("Saldo insuficiente na conta de origem");
        }

        destino.depositar(valor);
        contaRepository.save(origem);
        contaRepository.save(destino);

        Transacao t = new Transacao(origem, destino, valor, "TRANSFERENCIA");
        return transacaoRepository.save(t);
    }


    @Transactional
    public Transacao despositar(Integer idOrigem, double valor) {
        ContaCorrente origem = contaRepository.findById(idOrigem)
                .orElseThrow(() -> new RuntimeException("Conta origem não encontrada"));

        if (valor <= 0) {
            throw new RuntimeException("Valor menor que zero");
        }

        origem.depositar(valor);
        contaRepository.save(origem);

        Transacao t = new Transacao(origem, valor, "DEPOSITO");
        return transacaoRepository.save(t);
    }
}
