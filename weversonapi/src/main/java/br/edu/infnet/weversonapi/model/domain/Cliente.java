package br.edu.infnet.weversonapi.model.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class Cliente extends Pessoa {

    @NotNull(message = "A matrícula é obrigatória.")
    @Min(value = 1, message = "A matrícula deve ser um número positivo maior q zero.")
    private int matricula;

    @NotNull(message = "O salário é obrigatório.")
    @Min(value = 0, message = "O salário não pode ser negativo.")
    private double salario;

    private boolean ativo;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "endereco_id")
    @Valid
    private Endereco endereco;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ContaCorrente> contasCorrentes;



    @Override
    public String toString() {
        return String.format(
                "%s | Matrícula: %05d | Salário: R$ %8.2f | Ativo: %-3s | Endereco: %s",
                super.toString(),
                matricula,
                salario,
                ativo ? "Sim" : "Não",
                endereco
        );
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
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

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<ContaCorrente> getContasCorrentes() {
        return contasCorrentes;
    }

    public void setContasCorrentes(List<ContaCorrente> contasCorrentes) {
        this.contasCorrentes = contasCorrentes;
    }

}
