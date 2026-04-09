import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.println("Gerenciador de gastos:");
		Scanner scan = new Scanner(System.in);
		GerenciadorDeGastos gastos = new GerenciadorDeGastos();

		int opcao = 1;
		while (opcao != 0) {
			opcao = opcaoMenu(scan);
			if (opcao == 1) {// adiciona gasto
				addContato(gastos, scan);
			} else if (opcao == 2) {
             System.out.println("Total gasto: "+ gastos.calcularGasto());
			}else if (opcao == 3) {
			    Gasto maior = gastos.maiorGasto();
			    if (maior == null) {
			        System.out.println("Nenhum gasto registrado ainda.");
			    } else {
			        System.out.println("Maior gasto: " + maior);
			    }

			}else if(opcao == 4) {
				System.out.println("Lista de gastos: ");
				System.out.println(gastos);
			}else if(opcao == 5) {
				deletaId(scan,gastos);
			}
		}

	}

	public static int opcaoMenu(Scanner sc) {
		int opcao = 1;
		boolean opcaoValida = false;
		while (!opcaoValida) {
			System.out.println("Entre com uma das seguintes opções");
			System.out.println("1 : Registrar gasto");
			System.out.println("2 : Consultar o total de gastos");
			System.out.println("3 : Consulta o maior gasto");
			System.out.println("4 : Consultar lista de gastos");
			System.out.println("5 : Deletar gasto");
			System.out.println("0 : Sair");
			try {
				String entrada = sc.nextLine();
				opcao = Integer.parseInt(entrada);
				if (opcao == 1 || opcao == 2 || opcao == 3 || opcao == 4 || opcao == 5 || opcao == 0) {
					opcaoValida = true;
				}else {
					System.out.println("Entre com um valor entre 0 a 5");
				}
			} catch (Exception e) {
				System.out.println("Entrada inválida digite novamente");
			}
		}
		return opcao;
	}
	
	public static void deletaId(Scanner sc, GerenciadorDeGastos g){
		   System.out.println("Digite o id do gasto que será excluído: ");
		    try {
		        int del = Integer.parseInt(sc.nextLine());
		        g.deletePeloId(del);
		        System.out.println("Gasto removido com sucesso!");
		    } catch (NumberFormatException e) {
		        System.out.println("ID inválido, digite apenas números");
		    }
		}
	
	

	public static void addContato(GerenciadorDeGastos g, Scanner sc) {
		Gasto gastoAdicionado = new Gasto();
		System.out.println("Digite o nome do gasto: ");
		String nome = sc.nextLine();
		System.out.println("Digite o valor do gasto: ");
		double gasto = sc.nextDouble();
		if (gasto <= 0) {
		    System.out.println("O valor deve ser maior que zero");
		    return;
		}
		sc.nextLine();
		System.out.println("Digite a categoria do gasto: CONTAS, ALIMENTO, UTILIDADES");
		try {
		String entradaCat = sc.nextLine();
		Categoria gastocat = Categoria.valueOf(entradaCat.toUpperCase());
		gastoAdicionado.setCat(gastocat);
		}catch (IllegalArgumentException e) {
			System.out.println("Categoria inválida! Use: CONTAS, ALIMENTO, UTILIDADES");
			return;
		}
		gastoAdicionado.setNome(nome);
		gastoAdicionado.setValor(gasto);
		g.adicionarGasto(gastoAdicionado);
        System.out.println("Gasto registrado: ");
        System.out.println(gastoAdicionado);
	}
}
