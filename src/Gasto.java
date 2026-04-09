
public class Gasto {
	
	private static int contador = 0;
	private int id;
	private String nome;
	private double valor;
	private Categoria cat;

	public Gasto() {
		++contador;
		this.id = contador;
	}
	
	public Gasto(String nome, double valor, Categoria cat) {
		this.id = ++contador;
		this.nome = nome;
		this.valor = valor;
		this.cat = cat;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}



	public Categoria getCat() {
		return cat;
	}

	public void setCat(Categoria cat) {
		this.cat = cat;
	}
	

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(" | Id: "+ id +" | Nome do gasto: " + nome +  String.format(" | Valor: R$ %.2f", valor) + " | Categoria: " + cat + " |");
		return sb.toString();
		
	}
	

}
