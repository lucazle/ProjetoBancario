package service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import dao.ContaDAO;
import dao.TransacaoDAO;
import model.Conta;
import model.ContaPoupanca;
import model.TipoTransacao;
import model.Transacao;

public class ContaPoupancaService {

    private final ContaDAO contaDAO;
    private final TransacaoDAO transacaoDAO;

    public ContaPoupancaService(ContaDAO contaDAO, TransacaoDAO transacaoDAO) {
        this.contaDAO = contaDAO;
        this.transacaoDAO = transacaoDAO;
    }

    public void sacar(ContaPoupanca conta, BigDecimal valor) {
        conta.sacar(valor);  // A regra de saldo está dentro da classe ContaPoupanca
        contaDAO.update(conta);

        Transacao transacao = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.DEBITO, conta, null);
        transacaoDAO.save(transacao);

        System.out.println("Saque realizado e registrado.");
    }

    public void depositar(ContaPoupanca conta, BigDecimal valor) {
        conta.depositar(valor);
        contaDAO.update(conta);

        Transacao transacao = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.CREDITO, null, conta);
        transacaoDAO.save(transacao);

        System.out.println("Depósito realizado e registrado.");
    }

    public void transferir(ContaPoupanca origem, Conta destino, BigDecimal valor) {
        origem.transferir(destino, valor); // A regra do saque está na classe ContaPoupanca
        contaDAO.update(origem);
        contaDAO.update(destino);

        // Registrar as duas transações de transferência
        Transacao debito = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.TRANSACAO_DEBITO, origem, destino);
        Transacao credito = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.TRANSACAO_CREDITO, origem, destino);
        transacaoDAO.save(debito);
        transacaoDAO.save(credito);

        System.out.println("Transferência realizada e registrada.");
    }

    public void aplicarJuros(ContaPoupanca conta) {
        if (LocalDate.now().getDayOfMonth() == conta.getDataAniversario().getDayOfMonth()) {
            BigDecimal rendimento = conta.getSaldo().multiply(conta.getTaxaRendimento());
            conta.depositar(rendimento);
            contaDAO.update(conta);

            System.out.println("Juros aplicados à conta poupança.");
        } else {
            System.out.println("Hoje não é a data de aniversário da conta. Juros não aplicados.");
        }
    }

    public BigDecimal consultarSaldo(ContaPoupanca conta) {
        return conta.getSaldo();
    }
}
