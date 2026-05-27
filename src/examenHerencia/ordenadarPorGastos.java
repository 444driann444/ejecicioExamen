package examenHerencia;

import java.util.Comparator;

public class ordenadarPorGastos implements Comparator<Cliente> {

	@Override
	public int compare(Cliente o1, Cliente o2) {
		// TODO Auto-generated method stub
		if(o1.getGastos() < o2.getGastos()) {
			return -1;
		}else if(o1.getGastos() > o2.getGastos()) {
			return 1;
		}else {
			return 0;
		}
	}

}
