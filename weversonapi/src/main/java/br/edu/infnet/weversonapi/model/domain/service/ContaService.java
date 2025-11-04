package br.edu.infnet.weversonapi.model.domain.service;

import br.edu.infnet.weversonapi.dto.ClienteDTO;
import br.edu.infnet.weversonapi.dto.ContaDTO;
import br.edu.infnet.weversonapi.exceptions.ClienteInvalidoException;
import br.edu.infnet.weversonapi.exceptions.ClienteNaoEncontratoException;
import br.edu.infnet.weversonapi.exceptions.ContaInvalidaException;
import br.edu.infnet.weversonapi.exceptions.ContaNaoEncontradaException;
import br.edu.infnet.weversonapi.interfaces.CrudService;
import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.Conta;
import br.edu.infnet.weversonapi.model.domain.ContaCorrente;
import br.edu.infnet.weversonapi.repository.ClienteRepository;
import br.edu.infnet.weversonapi.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ContaService implements CrudService<ContaDTO, Integer> {

    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;

    public ContaService(ContaRepository contaRepository, ClienteRepository clienteRepository) {
        this.contaRepository = contaRepository;
        this.clienteRepository = clienteRepository;
    }

    private void validar(ContaDTO conta) {
        //rn1 - o conta não pode estar nulo (conta == null)
        if (conta == null) {
            throw new IllegalArgumentException("O conta não pode estar nulo!!");
        }

        //rn2 - o nome do conta é uma informação obrigatória (conta.nome == null OU conta.nome.vazio)
        if (conta.getNumero() == null || conta.getNumero().trim().isEmpty()) {
            throw new ContaInvalidaException("O número da conta é uma informação obrigatória!!!");
        }

    }

    public void validarInclusao(ContaDTO dto, ContaCorrente conta) {

        if(dto.getNumero() != null && !dto.getNumero().trim().isEmpty()) {
           Optional<ContaCorrente> contaCorrente =  contaRepository.findByNumero(dto.getNumero());
           if(contaCorrente.isPresent()) {
               throw new ContaInvalidaException("Número da conta já existente!!!");
           }
        }

        if(dto.getCodigoCliente() != null){
            Optional<Cliente> cliente =  clienteRepository.findById(dto.getCodigoCliente());
            if(cliente.isPresent()){
                conta.setCliente(cliente.get());
            }else {
                throw new ClienteNaoEncontratoException("Não foi encontrado o Cliente");

            }

        }else{
            throw new ClienteInvalidoException("Não foi informado o Cliente");
        }
    }

    @Override
    public ContaDTO incluir(ContaDTO dto) {

        validar(dto);

        ContaCorrente conta = ContaDTO.toEntity(dto);
        validarInclusao(dto, conta);

        return ContaDTO.toDTO(contaRepository.save(conta));
    }

    @Override
    public List<ContaDTO> obterLista() {

        return new ArrayList<ContaDTO>(ContaDTO.parseListObjects(contaRepository.findAll()));
    }

    @Override
    public ContaDTO alterar(Integer id, ContaDTO conta) {

        validar(conta);
        Optional<ContaCorrente> contaCorrente = contaRepository.findById(id);
        if(contaCorrente.isPresent()) {
            contaCorrente.get().setLimite(conta.getLimite());
            return ContaDTO.toDTO(contaRepository.save(contaCorrente.get()));
        }else{
            throw new ContaNaoEncontradaException("Conta não encontrada!!!");
        }

    }

    @Override
    public void excluir(Integer id) {
        ContaCorrente conta = contaRepository.findById(id).orElse(null);
        if(conta != null){
            contaRepository.delete(conta);
        }
    }

    @Override
    public ContaDTO obterPorId(Integer id) {
        //rn4 - o ID utilizado na busca do vendedor não pode ser nulo/zero (o parâmetro ID = null OU ID = 0)
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("o ID utilizado na busca da conta não pode ser nulo/zero/negativo");
        }

        ContaCorrente conta = contaRepository.findById(id).orElse(null);

        //rn5 - o conta com o ID x não foi encontrado (conta == null)
        if (conta == null) {
            throw new ContaNaoEncontradaException("A conta com o ID [" + id + "] não foi encontrado!");
        }

        return ContaDTO.toDTO(conta);
    }

    public Conta inativar(Integer id) {

        Conta conta = contaRepository.findById(id).orElse(null);

        if(conta != null){
            if (!conta.isAtivo()) {
                System.err.println("O conta " + conta.getNumero() + " não está inativo!");
                return conta;
            }

            conta.setAtivo(false);
        }

        return conta;
    }
}
