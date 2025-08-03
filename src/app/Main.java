package app;

import dao.ClienteDAO;
import dao.ContaDAO;
import dao.TransacaoDAO;
import database.MySqlDatabaseImpl;
import model.Cliente;
import model.ContaCorrente;
import model.ContaPoupanca;
import service.ContaCorrenteService;
import service.ContaPoupancaService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Inicializando DAO's e Services
        var connection = new MySqlDatabaseImpl();
        var clienteDAO = new ClienteDAO(connection);
        var contaDAO = new ContaDAO(connection);
        var transacaoDAO = new TransacaoDAO(connection);

        var contaCorrenteService = new ContaCorrenteService(contaDAO, transacaoDAO);
        var contaPoupancaService = new ContaPoupancaService(contaDAO, transacaoDAO);

        // 1. Criar Cliente 1 e ContaCorrente
        Cliente cliente1 = new Cliente(null, "33333333333", "Cliente Corrente", LocalDate.of(1990, 1, 1));
        clienteDAO.save(cliente1);
        cliente1 = clienteDAO.findById(1L);

        ContaCorrente contaCorrente = new ContaCorrente(
                3001L, "3001", BigDecimal.ZERO, LocalDate.now(), true, cliente1,
                new BigDecimal("500.00"), new BigDecimal("5.00")
        );
        contaDAO.save(contaCorrente);

        // 2. Criar Cliente 2 e ContaPoupanca
        Cliente cliente2 = new Cliente(null, "44444444444", "Cliente Poupanca", LocalDate.of(1995, 5, 5));
        clienteDAO.save(cliente2);
        cliente2 = clienteDAO.findById(2L);

        ContaPoupanca contaPoupanca = new ContaPoupanca(
                3002L, "3002", BigDecimal.ZERO, LocalDate.now(), true, cliente2,
                new BigDecimal("0.005"), LocalDate.now()
        );
        contaDAO.save(contaPoupanca);

        // 3. Depositar em ambas as contas
        contaCorrenteService.depositar(contaCorrente, new BigDecimal("1000.00"));
        contaPoupancaService.depositar(contaPoupanca, new BigDecimal("500.00"));

        // 4. Sacar de ambas as contas
        contaCorrenteService.sacar(contaCorrente, new BigDecimal("200.00"));
        contaPoupancaService.sacar(contaPoupanca, new BigDecimal("100.00"));

        // 5. Transferir da ContaCorrente para ContaPoupanca
        contaCorrenteService.transferir(contaCorrente, contaPoupanca, new BigDecimal("300.00"));

        // 6. Aplicar juros na ContaPoupanca
        contaPoupancaService.aplicarJuros(contaPoupanca);

        // 7. Mostrar saldo final
        var contaCorrenteAtualizada = contaDAO.findById(3001L);
        var contaPoupancaAtualizada = contaDAO.findById(3002L);

        System.out.println("\n--- SALDOS FINAIS ---");
        System.out.println("Conta Corrente (3001): " + contaCorrenteAtualizada.getSaldo());
        System.out.println("Conta Poupança (3002): " + contaPoupancaAtualizada.getSaldo());

        // 8. Listar Transações
        System.out.println("\n--- TRANSAÇÕES REGISTRADAS ---");
        transacaoDAO.findAll().forEach(System.out::println);
    }
}
