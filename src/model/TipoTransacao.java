package model;

public enum TipoTransacao {

	CREDITO(1),
	DEBITO(2),
	TRANSACAO_CREDITO(3),
    TRANSACAO_DEBITO(4);
	
	private final int valor;
	
	private TipoTransacao(int valor) {
		this.valor = valor;
	}
	
	public int getValor() {
		return valor;
	}
	
	public static TipoTransacao getEnumFromValor(int valor) {
		for(TipoTransacao t : TipoTransacao.values()) {
			if(t.getValor() == valor)
				return t;
		}
		throw new IllegalArgumentException("TipoTransacao inválido: " + valor);
	}
}
