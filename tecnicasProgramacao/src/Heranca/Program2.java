package Heranca;

public class Program2 {
	public static void main(String[] args) {
		Gerente gerente = new Gerente();

        gerente.setNome("Carlos");
        gerente.setIdade(35);
        gerente.setMatricula("G001");
        gerente.setNomeGerencia("Financeiro");
        gerente.setSalario(5000);

        // VENDEDOR
        Vendedor vendedor = new Vendedor();

        vendedor.setNome("João");
        vendedor.setSalario(2500);
        vendedor.setValorVendas(10000);
        vendedor.setQntVendas(20);

        // CLIENTE
        Cliente cliente = new Cliente();

        cliente.setNome("Maria");
        cliente.setIdade(28);
        cliente.setSexo("Feminino");
        cliente.setValorDivida(1500);
        cliente.setAnoNascim(1998);

        // SAÍDAS
        System.out.println("=== GERENTE ===");
        System.out.println(gerente);

        System.out.println("\n=== VENDEDOR ===");
        System.out.println(vendedor);

        System.out.println("\n=== CLIENTE ===");
        System.out.println(cliente);
    }

	}


