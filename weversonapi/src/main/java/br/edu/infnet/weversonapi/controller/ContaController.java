package br.edu.infnet.weversonapi.controller;

import br.edu.infnet.weversonapi.dto.ContaDTO;
import br.edu.infnet.weversonapi.model.domain.Conta;
import br.edu.infnet.weversonapi.model.domain.ContaCorrente;
import br.edu.infnet.weversonapi.model.domain.service.ContaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @PostMapping
    public ResponseEntity<ContaDTO> incluir(@Valid @RequestBody ContaDTO conta) {

        ContaDTO contaIncluida = contaService.incluir(conta);

        return ResponseEntity.status(HttpStatus.CREATED).body(contaIncluida);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaDTO> alterar(@PathVariable Integer id, @RequestBody ContaDTO conta) {

        ContaDTO contaAlterada = contaService.alterar(id, conta);

        return ResponseEntity.ok(contaAlterada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        contaService.excluir(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ContaDTO>> obterLista() {

        List<ContaDTO> lista = contaService.obterLista();

        if(lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaDTO> obterPorId(@PathVariable Integer id) {

        ContaDTO contaObtida = contaService.obterPorId(id);

        return ResponseEntity.ok(contaObtida);
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Conta> inativar(@PathVariable Integer id) {

        Conta contaInativada = contaService.inativar(id);

        return ResponseEntity.ok(contaInativada);
    }
}
