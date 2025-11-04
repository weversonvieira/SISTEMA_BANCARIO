package br.edu.infnet.weversonapi.model.domain.service;

import br.edu.infnet.weversonapi.clients.ViaCepFeignClient;
import br.edu.infnet.weversonapi.dto.ClienteDTO;
import br.edu.infnet.weversonapi.exceptions.ClienteInvalidoException;
import br.edu.infnet.weversonapi.exceptions.ClienteNaoEncontratoException;
import br.edu.infnet.weversonapi.interfaces.CrudService;
import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.Endereco;
import br.edu.infnet.weversonapi.repository.ClienteRepository;
import br.edu.infnet.weversonapi.repository.ContaRepository;
import br.edu.infnet.weversonapi.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ClienteService implements CrudService<ClienteDTO, Integer> {

    private final ClienteRepository clienteRepository;
    private final ViaCepFeignClient viaCepFeignClient;

    public ClienteService(ClienteRepository clienteRepository, ViaCepFeignClient viaCepFeignClient) {
        this.clienteRepository = clienteRepository;
        this.viaCepFeignClient = viaCepFeignClient;
    }


    private void validar(ClienteDTO cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("O cliente não pode estar nulo!!");
        }

        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new ClienteInvalidoException("O nome do cliente é uma informação obrigatória!!!");
        }

    }

    public void validarInclusao(ClienteDTO dto) {
        if (dto.getCpf() == null || dto.getCpf().trim().isEmpty()) {
            throw new ClienteInvalidoException("O cpf do cliente é uma informação obrigatória!!!");
        } else {
            Optional<Cliente> cli = clienteRepository.findByCpf(dto.getCpf());
            if (cli.isPresent()) {
                throw new ClienteInvalidoException("O cpf do cliente já foi cadastrado!!!");

            }
        }
    }

    @Override
    public ClienteDTO incluir(ClienteDTO dto) {

        validar(dto);
        validarInclusao(dto);

        Endereco endereco = viaCepFeignClient.findByCep(dto.getCep());
        Cliente cliente = ClienteDTO.toEntity(dto, endereco);
        ClienteDTO clienteDTO = ClienteDTO.toDTO(clienteRepository.save(cliente));

        return dto;
    }

    @Override
    public List<ClienteDTO> obterLista() {

        return new ArrayList<ClienteDTO>(ClienteDTO.parseListObjects(clienteRepository.findAll()));
    }

    @Override
    public ClienteDTO alterar(Integer id, ClienteDTO cliente) {

        validar(cliente);

        Optional<Cliente> cliente1 = clienteRepository.findByCpf(cliente.getCpf());
        cliente1.get().setNome(cliente.getNome());
        cliente1.get().setSalario(cliente.getSalario());
        cliente1.get().setMatricula(cliente.getMatricula());
        clienteRepository.save(cliente1.get());

        return cliente;
    }

    @Override
    public void excluir(Integer id) {
        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if (cliente != null) {
            clienteRepository.delete(cliente);
        }

    }

    @Override
    public ClienteDTO obterPorId(Integer id) {
        //rn4 - o ID utilizado na busca do vendedor não pode ser nulo/zero (o parâmetro ID = null OU ID = 0)
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("o ID utilizado na busca do vendedor não pode ser nulo/zero/negativo");
        }

        Cliente cliente = clienteRepository.findById(id).orElse(null);
        ClienteDTO clienteDTO = ClienteDTO.toDTO(cliente);

        //rn5 - o cliente com o ID x não foi encontrado (cliente == null)
        if (cliente == null) {
            throw new ClienteNaoEncontratoException("O cliente com o ID [" + id + "] não foi encontrado!");
        }

        return clienteDTO;
    }

    public Cliente inativar(Integer id) {

        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if (cliente != null) {
            if (!cliente.isAtivo()) {
                System.err.println("O cliente " + cliente.getNome() + " não está inativo!");
                return cliente;
            }

            cliente.setAtivo(false);
        }


        return cliente;
    }
}
