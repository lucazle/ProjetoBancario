package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
	
	public abstract class Conta {
	    private Long id;
	    protected String numeroConta;
	    protected BigDecimal saldo;
	    private LocalDate dataAbertura;
	    private boolean status;
	    private Cliente cliente;
	    protected List<Transacao> transacoes = new ArrayList<>();
	    
		public Conta() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Conta(Long id, String numeroConta, BigDecimal saldo, LocalDate dataAbertura, boolean status,
				Cliente cliente) {
			super();
			this.id = id;
			this.numeroConta = numeroConta;
			this.saldo = saldo;
			this.dataAbertura = dataAbertura;
			this.status = status;
			this.cliente = cliente;
		}
		
		 public abstract void sacar(BigDecimal valor);
		 public abstract void depositar(BigDecimal valor);
		 public abstract void transferir(Conta destino, BigDecimal valor);
		    
		public Long getId() {
			return id;
		}
		public String getNumeroConta() {
			return numeroConta;
		}
		public BigDecimal getSaldo() {
			return saldo;
		}
		public LocalDate getDataAbertura() {
			return dataAbertura;
		}
		public boolean isStatus() {
			return status;
		}
		public Cliente getCliente() {
			return cliente;
		}
		public List<Transacao> getTransacoes() {
			return transacoes;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public void setNumeroConta(String numeroConta) {
			this.numeroConta = numeroConta;
		}
		public void setSaldo(BigDecimal saldo) {
			this.saldo = saldo;
		}
		public void setDataAbertura(LocalDate dataAbertura) {
			this.dataAbertura = dataAbertura;
		}
		public void setStatus(boolean status) {
			this.status = status;
		}
		public void setCliente(Cliente cliente) {
			this.cliente = cliente;
		}
		public void setTransacoes(List<Transacao> transacoes) {
			this.transacoes = transacoes;
		}
		@Override
		public String toString() {
			return "Conta [id=" + id + ", numeroConta=" + numeroConta + ", saldo=" + saldo + ", dataAbertura="
					+ dataAbertura + ", status=" + status + ", cliente=" + cliente + "]";
		}
		@Override
		public int hashCode() {
			return Objects.hash(id);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Conta other = (Conta) obj;
			return Objects.equals(id, other.id);
		}
}