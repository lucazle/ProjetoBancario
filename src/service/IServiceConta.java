package service;

import model.Conta;
import java.math.BigDecimal;

public interface IServiceConta {
	
    void sacar(Conta conta, BigDecimal valor);
    
    void depositar(Conta conta, BigDecimal valor);
    
    void transferir(Conta origem, Conta destino, BigDecimal valor);
    
    BigDecimal consultarSaldo(Conta conta);
    
}