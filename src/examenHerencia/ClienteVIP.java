package examenHerencia;

public class ClienteVIP extends Cliente {
	private float puntosVip = 0;

	public ClienteVIP(String nombre, String dni) {
		super(nombre, dni);
		this.puntosVip = puntosVip;
	}

	
	@Override
	public float realizarCompra(float compra) {
		super.realizarCompra(compra);
		float calculo = compra/10;
		puntosVip += calculo;
		return puntosVip;
	}


	public float getPuntosVip() {
		return puntosVip;
	}

	public void setPuntosVip(float puntosVip) {
		this.puntosVip = puntosVip;
	}


	@Override
	public String toString() {
		return super.toString() +"ClienteVIP [puntosVip=" + puntosVip ;
	}


	





	
	
	

	
}
