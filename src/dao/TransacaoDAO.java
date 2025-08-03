package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import database.IConnection;
import model.Conta;
import model.ContaCorrente;
import model.TipoTransacao;
import model.Transacao;

public class TransacaoDAO implements IEntityDAO<Transacao> {

    private final IConnection connectionProvider;

    public TransacaoDAO(IConnection connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public void save(Transacao transacao) {
        String sql = "INSERT INTO transacoes (data, valor, tipo, numero_conta_origem, numero_conta_destino) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(transacao.getData()));
            stmt.setBigDecimal(2, transacao.getValor());
            stmt.setInt(3, transacao.getTipo().getValor());

            if (transacao.getContaOrigem() != null) {
                stmt.setLong(4, Long.parseLong(transacao.getContaOrigem().getNumeroConta()));
            } else {
                stmt.setNull(4, Types.BIGINT);
            }

            if (transacao.getContaDestino() != null) {
                stmt.setLong(5, Long.parseLong(transacao.getContaDestino().getNumeroConta()));
            } else {
                stmt.setNull(5, Types.BIGINT);
            }

            stmt.executeUpdate();
            System.out.println("Transação registrada com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Transacao findById(Long id) {
        String sql = "SELECT * FROM transacoes WHERE id = ?";
        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToTransacao(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Transacao> findAll() {
        List<Transacao> transacoes = new ArrayList<>();
        String sql = "SELECT * FROM transacoes";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                transacoes.add(mapResultSetToTransacao(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transacoes;
    }

    @Override
    public void update(Transacao transacao) {
        throw new UnsupportedOperationException("Atualização de transações não é permitida.");
    }

    @Override
    public void remove(Transacao transacao) {
        String sql = "DELETE FROM transacoes WHERE id = ?";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, transacao.getIdTransacao());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Transação deletada com sucesso!");
            } else {
                System.out.println("Nenhuma transação foi deletada.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Transacao mapResultSetToTransacao(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        LocalDateTime data = rs.getTimestamp("data").toLocalDateTime();
        BigDecimal valor = rs.getBigDecimal("valor");
        TipoTransacao tipo = TipoTransacao.getEnumFromValor(rs.getInt("tipo"));
        Long contaOrigemId = rs.getLong("numero_conta_origem");
        Long contaDestinoId = rs.getLong("numero_conta_destino");

        Conta contaOrigem = null;
        Conta contaDestino = null;

        if (contaOrigemId != 0) {
            contaOrigem = new ContaCorrente(contaOrigemId, String.valueOf(contaOrigemId), null, null, true, null, null, null);
        }
        if (contaDestinoId != 0) {
            contaDestino = new ContaCorrente(contaDestinoId, String.valueOf(contaDestinoId), null, null, true, null, null, null);
        }

        return new Transacao(id, data, valor, tipo, contaOrigem, contaDestino);
    }
}
