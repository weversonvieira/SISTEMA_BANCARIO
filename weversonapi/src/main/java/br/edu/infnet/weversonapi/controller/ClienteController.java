package br.edu.infnet.weversonapi.controller;

import br.edu.infnet.weversonapi.dto.ClienteDTO;
import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> incluir(@Valid @RequestBody ClienteDTO cliente) {

       ClienteDTO clienteDTO = clienteService.incluir(cliente);

        return ResponseEntity.status(HttpStatus.CREATED).body(clienteDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> alterar(@PathVariable Integer id, @RequestBody ClienteDTO clienteDTO) {

        ClienteDTO clienteAlterado = clienteService.alterar(id, clienteDTO);

        return ResponseEntity.ok(clienteAlterado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        clienteService.excluir(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> obterLista() {

        List<ClienteDTO> lista = clienteService.obterLista();

        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obterPorId(@PathVariable Integer id) {

        ClienteDTO clienteObtido = clienteService.obterPorId(id);

        return ResponseEntity.ok(clienteObtido);
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Cliente> inativar(@PathVariable Integer id) {

        Cliente clienteInativado = clienteService.inativar(id);

        return ResponseEntity.ok(clienteInativado);
    }
}
