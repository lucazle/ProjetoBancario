package service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import dao.ContaDAO;
import dao.TransacaoDAO;
import model.Conta;
import model.ContaCorrente;
import model.TipoTransacao;
import model.Transacao;

public class ContaCorrenteService {

    private final ContaDAO contaDAO;
    private final TransacaoDAO transacaoDAO;

    public ContaCorrenteService(ContaDAO contaDAO, TransacaoDAO transacaoDAO) {
        this.contaDAO = contaDAO;
        this.transacaoDAO = transacaoDAO;
    }

    public void sacar(ContaCorrente conta, BigDecimal valor) {
        conta.sacar(valor); // Regras de limite estão na classe ContaCorrente
        contaDAO.update(conta);

        Transacao transacao = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.DEBITO, conta, null);
        transacaoDAO.save(transacao);

        System.out.println("Saque realizado e registrado.");
    }

    public void depositar(ContaCorrente conta, BigDecimal valor) {
        conta.depositar(valor);
        contaDAO.update(conta);

        Transacao transacao = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.CREDITO, null, conta);
        transacaoDAO.save(transacao);

        System.out.println("Depósito realizado e registrado.");
    }

    public void transferir(ContaCorrente origem, Conta destino, BigDecimal valor) {
        BigDecimal valorComTaxa = valor.add(origem.getTaxaManutencao());

        origem.transferir(destino, valorComTaxa); // A regra de saque já respeita o limite dentro do método
        contaDAO.update(origem);
        contaDAO.update(destino);

        // Registrar as duas transações de transferência
        Transacao debito = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.TRANSACAO_DEBITO, origem, destino);
        Transacao credito = new Transacao(null, LocalDateTime.now(), valor, TipoTransacao.TRANSACAO_CREDITO, origem, destino);
        transacaoDAO.save(debito);
        transacaoDAO.save(credito);

        System.out.println("Transferência realizada e registrada (taxa aplicada).");
    }

    public BigDecimal consultarSaldo(ContaCorrente conta) {
        return conta.getSaldo();
    }
}
