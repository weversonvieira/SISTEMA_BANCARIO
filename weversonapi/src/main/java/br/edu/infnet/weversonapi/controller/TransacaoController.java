package br.edu.infnet.weversonapi.controller;

import br.edu.infnet.weversonapi.model.domain.Transacao;
import br.edu.infnet.weversonapi.model.domain.service.TransacaoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping("/transferir")
    public Transacao transferir(@RequestParam Integer origem,
                                @RequestParam Integer destino,
                                @RequestParam double valor) {
        return transacaoService.transferir(origem, destino, valor);
    }

    @PostMapping("/depositar")
    public Transacao depositar(@RequestParam Integer destino,
            @RequestParam double valor) {
        return transacaoService.despositar(destino, valor);
    }
}
