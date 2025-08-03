package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ContaCorrente extends Conta {
    private BigDecimal limiteChequeEspecial;
    private BigDecimal taxaManutencao;

    public ContaCorrente() {
        super();
        this.limiteChequeEspecial = BigDecimal.valueOf(500.00); // valor padrão
        this.taxaManutencao = BigDecimal.valueOf(0.005);         // valor padrão
    }
    
    public ContaCorrente(Long id, String numeroConta, BigDecimal saldo, LocalDate dataAbertura, boolean status, Cliente cliente, BigDecimal limiteChequeEspecial, BigDecimal taxaManutencao) {
        super(id, numeroConta, saldo, dataAbertura, status, cliente);
        this.limiteChequeEspecial = BigDecimal.valueOf(500.00);
        this.taxaManutencao = BigDecimal.valueOf(10.00);
    }

    @Override
    public void sacar(BigDecimal valor) {
        BigDecimal saldoDisponivel = this.saldo.add(this.limiteChequeEspecial);
        if (valor.compareTo(saldoDisponivel) <= 0) {
            this.saldo = this.saldo.subtract(valor);
        } else {
            throw new IllegalArgumentException("Saldo insuficiente (incluindo cheque especial).");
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
    public BigDecimal getLimiteChequeEspecial() { return limiteChequeEspecial; }
    public void setLimiteChequeEspecial(BigDecimal limiteChequeEspecial) { this.limiteChequeEspecial = limiteChequeEspecial; }

    public BigDecimal getTaxaManutencao() { return taxaManutencao; }
    public void setTaxaManutencao(BigDecimal taxaManutencao) { this.taxaManutencao = taxaManutencao; }
}
