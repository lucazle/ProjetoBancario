package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transacao {
	private Long idTransacao;
    private LocalDateTime data;
    private BigDecimal valor;
    private TipoTransacao tipo;
    private Conta contaOrigem;
    private Conta contaDestino;
    
	public Transacao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Transacao(Long idTransacao, LocalDateTime data, BigDecimal valor, TipoTransacao tipo, 
			Conta contaOrigem, Conta contaDestino) {
		super();
		this.idTransacao = idTransacao;
		this.data = data;
		this.valor = valor;
		this.tipo = tipo;
		this.contaOrigem = contaOrigem;
		this.contaDestino = contaDestino;
	}

	public Long getIdTransacao() {
		return idTransacao;
	}

	public void setIdTransacao(Long idTransacao) {
		this.idTransacao = idTransacao;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public TipoTransacao getTipo() {
		return tipo;
	}

	public void setTipo(TipoTransacao tipo) {
		this.tipo = tipo;
	}

	public Conta getContaOrigem() {
		return contaOrigem;
	}

	public void setContaOrigem(Conta contaOrigem) {
		this.contaOrigem = contaOrigem;
	}

	public Conta getContaDestino() {
		return contaDestino;
	}

	public void setContaDestino(Conta contaDestino) {
		this.contaDestino = contaDestino;
	}
	
	

	@Override
	public String toString() {
		return "Transacao [idTransacao=" + idTransacao + ", data=" + data + ", valor=" + valor + ", contaOrigem="
				+ contaOrigem + ", contaDestino=" + contaDestino + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(idTransacao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Transacao other = (Transacao) obj;
		return Objects.equals(idTransacao, other.idTransacao);
	}
	
	
    
    

}
