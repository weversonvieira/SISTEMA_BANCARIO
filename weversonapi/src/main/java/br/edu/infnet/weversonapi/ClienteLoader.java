package br.edu.infnet.weversonapi;

import br.edu.infnet.weversonapi.clients.ViaCepFeignClient;
import br.edu.infnet.weversonapi.dto.ClienteDTO;
import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.Vendedor;
import br.edu.infnet.weversonapi.model.domain.service.ClienteService;
import br.edu.infnet.weversonapi.model.domain.service.VendedorService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collection;
import java.util.List;

@Order(1)
@Component
public class ClienteLoader implements ApplicationRunner {

    private final ClienteService clienteService;
    private final ViaCepFeignClient cepFeignClient;

    public ClienteLoader(ClienteService clienteService, ViaCepFeignClient cepFeignClient) {
        this.clienteService = clienteService;
        this.cepFeignClient = cepFeignClient;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        FileReader arquivo = new FileReader("clientes-listagem.csv");
        BufferedReader leitura = new BufferedReader(arquivo);

        String linha = leitura.readLine();
        String[] campos = null;

        while(linha != null) {

            campos = linha.split(";");

            ClienteDTO cliente = new ClienteDTO();
            cliente.setNome(campos[0]);
            cliente.setEmail(campos[1]);
            cliente.setCpf(campos[2]);
            cliente.setTelefone(campos[3]);
            cliente.setMatricula(Integer.valueOf(campos[4]));
            cliente.setSalario(Double.valueOf(campos[5]));
            cliente.setAtivo(Boolean.valueOf(campos[6]));
            cliente.setCep(campos[7]);

            clienteService.incluir(cliente);

            linha = leitura.readLine();
        }

        List<ClienteDTO> clienteDTOS = clienteService.obterLista();

        clienteDTOS.forEach(System.out::println);

        leitura.close();
    }

}
