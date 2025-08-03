package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ContaPoupanca extends Conta {
    private BigDecimal taxaRendimento;
    private LocalDate dataAniversario;

    public ContaPoupanca() {
        super();
        this.taxaRendimento = BigDecimal.valueOf(0.005); // 0.5% ao mês (exemplo)
        this.dataAniversario = LocalDate.now();           // padrão: hoje
    }
    
    public ContaPoupanca(Long id, String numeroConta, BigDecimal saldo, LocalDate dataAbertura, boolean status, Cliente cliente, BigDecimal taxaRendimento, LocalDate dataAniversario) {
        super(id, numeroConta, saldo, dataAbertura, status, cliente);
        this.taxaRendimento = BigDecimal.valueOf(0.005);;
        this.dataAniversario = LocalDate.now();
    }

    @Override
    public void sacar(BigDecimal valor) {
        if (valor.compareTo(this.saldo) <= 0) {
            this.saldo = this.saldo.subtract(valor);
        } else {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
    }

    @Override
    public void depositar(BigDecimal valor) {
        this.saldo = this.saldo.add(valor);
    }

    @Override
    public void transferir(Conta destino, BigDecimal valor) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    // Getters e Setters
    public BigDecimal getTaxaRendimento() { return taxaRendimento; }
    public void setTaxaRendimento(BigDecimal taxaRendimento) { this.taxaRendimento = taxaRendimento; }

    public LocalDate getDataAniversario() { return dataAniversario; }
    public void setDataAniversario(LocalDate dataAniversario) { this.dataAniversario = dataAniversario; }
}
