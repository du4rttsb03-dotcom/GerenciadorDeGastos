import java.util.ArrayList;

import java.util.List;

public class GerenciadorDeGastos {
	List<Gasto> gastos;

	public GerenciadorDeGastos() {
		this.gastos = new ArrayList<>();
	}

	public List<Gasto> getGastos() {
		return gastos;
	}

	public void setGastos(ArrayList<Gasto> gastos) {
		this.gastos = gastos;
	}

	public void adicionarGasto(Gasto gasto) {
		if (gasto != null) {
			gastos.add(gasto);
		}
	}
	
	
	public void deletePeloId(int id) {
		for(int i = 0; i < gastos.size();i++) {
			if(gastos.get(i).getId() == id) {
				gastos.remove(i);
			}
		}
	}

	public double calcularGasto() {
		double total = 0;	
		for (Gasto gasto : gastos) {
			total = total + gasto.getValor();
		}
		return total;

	}
	public Gasto maiorGasto() {
	    if (gastos == null || gastos.isEmpty()) {
	        return null;
	    }
	    Gasto maiorGasto = gastos.get(0);
	    for (int i = 1; i < gastos.size(); i++) {
	        if (gastos.get(i).getValor() > maiorGasto.getValor()) {
	            maiorGasto = gastos.get(i);
	        }
	    }
	    return maiorGasto;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder(1500);
		for (Gasto g : gastos) {
			sb.append(g + "\n");
		}
		return sb.toString();
	}

}
