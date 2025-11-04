package br.edu.infnet.weversonapi.dto;

import br.edu.infnet.weversonapi.clients.ViaCepFeignClient;
import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.ContaCorrente;
import br.edu.infnet.weversonapi.model.domain.Endereco;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class ClienteDTO implements Serializable {

    private int matricula;
    private String nome;
    private String cpf;
    private double salario;
    private boolean ativo;
    private String cep;
    private List<ContaCorrente> contasCorrentes;
    private String email;
    private String telefone;

    @JsonIgnore
    private Endereco endereco;


    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public List<ContaCorrente> getContasCorrentes() {
        return contasCorrentes;
    }

    public void setContasCorrentes(List<ContaCorrente> contasCorrentes) {
        this.contasCorrentes = contasCorrentes;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public static ClienteDTO toDTO(Cliente cliente) {
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setMatricula(cliente.getMatricula());
        clienteDTO.setNome(cliente.getNome());
        clienteDTO.setCpf(cliente.getCpf());
        clienteDTO.setSalario(cliente.getSalario());
        clienteDTO.setAtivo(cliente.isAtivo());
        clienteDTO.setContasCorrentes(cliente.getContasCorrentes());
        clienteDTO.setCep(clienteDTO.getCep());
        clienteDTO.setTelefone(cliente.getTelefone());
        clienteDTO.setEndereco(cliente.getEndereco());
        clienteDTO.setEmail(cliente.getEmail());
        return clienteDTO;

    }

    public static Cliente toEntity(ClienteDTO clienteDTO, Endereco endereco) {
        Cliente cliente = new Cliente();
        cliente.setMatricula(clienteDTO.getMatricula());
        cliente.setNome(clienteDTO.getNome());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setSalario(clienteDTO.getSalario());
        cliente.setAtivo(clienteDTO.isAtivo());
        cliente.setEndereco(endereco);
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefone(clienteDTO.getTelefone());
        cliente.setContasCorrentes(clienteDTO.getContasCorrentes());
        cliente.setEndereco(endereco);
        return cliente;

    }


    public static List<ClienteDTO> parseListObjects(List<Cliente> origin) {
        List<ClienteDTO> destinationObjects = new ArrayList<>();
        for (Cliente o : origin) {
            destinationObjects.add(toDTO(o));
        }

        return destinationObjects;
    }


}
