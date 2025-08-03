package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import database.IConnection;
import model.Cliente;
import model.Conta;
import model.ContaCorrente;
import model.ContaPoupanca;

public class ContaDAO implements IEntityDAO<Conta> {

    private final IConnection connectionProvider;

    public ContaDAO(IConnection connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public void save(Conta conta) {
        String sql = "INSERT INTO contas (numero_conta, saldo, data_abertura, status, id_cliente, tipo_conta, limite_cheque_especial, taxa_manutencao, taxa_rendimento, data_aniversario) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, Long.parseLong(conta.getNumeroConta()));
            stmt.setBigDecimal(2, conta.getSaldo());
            stmt.setDate(3, Date.valueOf(conta.getDataAbertura()));
            stmt.setBoolean(4, conta.isStatus());
            stmt.setLong(5, conta.getCliente().getId());

            if (conta instanceof ContaCorrente cc) {
                stmt.setInt(6, 1); // tipo_conta = 1 (Corrente)
                stmt.setBigDecimal(7, cc.getLimiteChequeEspecial());
                stmt.setBigDecimal(8, cc.getTaxaManutencao());
                stmt.setNull(9, Types.DECIMAL);
                stmt.setNull(10, Types.DATE);
            } else if (conta instanceof ContaPoupanca cp) {
                stmt.setInt(6, 2); // tipo_conta = 2 (Poupança)
                stmt.setNull(7, Types.DECIMAL);
                stmt.setNull(8, Types.DECIMAL);
                stmt.setBigDecimal(9, cp.getTaxaRendimento());
                stmt.setDate(10, Date.valueOf(cp.getDataAniversario()));
            }

            stmt.executeUpdate();
            System.out.println("Conta salva com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Conta findById(Long numeroConta) {
        String sql = "SELECT * FROM contas WHERE numero_conta = ?";
        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, numeroConta);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToConta(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Conta> findAll() {
        List<Conta> contas = new ArrayList<>();
        String sql = "SELECT * FROM contas";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                contas.add(mapResultSetToConta(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contas;
    }

    @Override
    public void update(Conta conta) {
    	 String sql = "UPDATE contas SET saldo = ?, status = ?, limite_cheque_especial = ?, taxa_manutencao = ?, taxa_rendimento = ?, data_aniversario = ? WHERE numero_conta = ?";

    	    try (Connection conn = connectionProvider.getConnection();
    	         PreparedStatement stmt = conn.prepareStatement(sql)) {

    	        stmt.setBigDecimal(1, conta.getSaldo());
    	        stmt.setBoolean(2, conta.isStatus());

    	        if (conta instanceof ContaCorrente cc) {
    	            stmt.setBigDecimal(3, cc.getLimiteChequeEspecial());
    	            stmt.setBigDecimal(4, cc.getTaxaManutencao());
    	            stmt.setNull(5, Types.DECIMAL);
    	            stmt.setNull(6, Types.DATE);
    	        } else if (conta instanceof ContaPoupanca cp) {
    	            stmt.setNull(3, Types.DECIMAL);
    	            stmt.setNull(4, Types.DECIMAL);
    	            stmt.setBigDecimal(5, cp.getTaxaRendimento());
    	            stmt.setDate(6, Date.valueOf(cp.getDataAniversario()));
    	        }

    	        stmt.setLong(7, Long.parseLong(conta.getNumeroConta()));

    	        int affectedRows = stmt.executeUpdate();
    	        if (affectedRows > 0) {
    	            System.out.println("Conta atualizada com sucesso!");
    	        } else {
    	            System.out.println("Nenhuma conta foi atualizada.");
    	        }

    	    } catch (SQLException e) {
    	        e.printStackTrace();
    	    }
    }

    @Override
    public void remove(Conta conta) {
    	 String sql = "DELETE FROM contas WHERE numero_conta = ?";

    	    try (Connection conn = connectionProvider.getConnection();
    	         PreparedStatement stmt = conn.prepareStatement(sql)) {

    	        stmt.setLong(1, Long.parseLong(conta.getNumeroConta()));

    	        int affectedRows = stmt.executeUpdate();
    	        if (affectedRows > 0) {
    	            System.out.println("Conta deletada com sucesso!");
    	        } else {
    	            System.out.println("Nenhuma conta foi deletada.");
    	        }

    	    } catch (SQLException e) {
    	        e.printStackTrace();
    	    }
    }

    // Método utilitário para mapear os dados do ResultSet para ContaCorrente ou ContaPoupanca
    private Conta mapResultSetToConta(ResultSet rs) throws SQLException {
        Long numeroConta = rs.getLong("numero_conta");
        BigDecimal saldo = rs.getBigDecimal("saldo");
        LocalDate dataAbertura = rs.getDate("data_abertura").toLocalDate();
        boolean status = rs.getBoolean("status");
        Long idCliente = rs.getLong("id_cliente");
        int tipoConta = rs.getInt("tipo_conta");

        // Aqui você precisa buscar o Cliente pelo idCliente (assumindo que você tem ClienteDAO)
        Cliente cliente = new Cliente(idCliente, null, null, null); // Busca real virá depois

        if (tipoConta == 1) {
            BigDecimal limiteChequeEspecial = rs.getBigDecimal("limite_cheque_especial");
            BigDecimal taxaManutencao = rs.getBigDecimal("taxa_manutencao");
            return new ContaCorrente(numeroConta, numeroConta.toString(), saldo, dataAbertura, status, cliente, limiteChequeEspecial, taxaManutencao);
        } else if (tipoConta == 2) {
            BigDecimal taxaRendimento = rs.getBigDecimal("taxa_rendimento");
            LocalDate dataAniversario = rs.getDate("data_aniversario").toLocalDate();
            return new ContaPoupanca(numeroConta, numeroConta.toString(), saldo, dataAbertura, status, cliente, taxaRendimento, dataAniversario);
        }

        return null;
    }
}
