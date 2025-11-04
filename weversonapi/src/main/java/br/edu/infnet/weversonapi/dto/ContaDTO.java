package br.edu.infnet.weversonapi.dto;

import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.Conta;
import br.edu.infnet.weversonapi.model.domain.ContaCorrente;
import jakarta.persistence.ManyToOne;

import java.util.ArrayList;
import java.util.List;

public class ContaDTO {

    protected String numero;
    protected double saldo;
    private boolean ativo;
    protected Integer codigoCliente;
    protected String nomeCliente;
    protected double limite;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Integer getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(Integer codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public static ContaDTO toDTO(ContaCorrente contaCorrente) {
        ContaDTO contaDTO = new ContaDTO();
        contaDTO.setNumero(contaCorrente.getNumero());
        contaDTO.setSaldo(contaCorrente.getSaldo());
        contaDTO.setAtivo(contaCorrente.isAtivo());
        contaDTO.setLimite(contaCorrente.getLimite());
        return contaDTO;
    }

    public static ContaCorrente toEntity(ContaDTO dto) {
        ContaCorrente contaCorrente = new ContaCorrente();
        contaCorrente.setNumero(dto.getNumero());
        contaCorrente.setSaldo(dto.getSaldo());
        contaCorrente.setAtivo(dto.isAtivo());
        contaCorrente.setLimite(dto.getLimite());
        return contaCorrente;
    }

    public static List<ContaDTO> parseListObjects(List<ContaCorrente> origin) {
        List<ContaDTO> destinationObjects = new ArrayList<>();
        for (ContaCorrente o : origin) {
            destinationObjects.add(toDTO(o));
        }

        return destinationObjects;
    }
}
