package semana08.projetoVendas;

public class RegistroVendasTestDrive {

    public static void main(String[] args) {
        RegistroVendas pedido = new RegistroVendas();

        System.out.println(pedido.registrar("Ana", "Espresso", 2));
        System.out.println(pedido.registrar("bia", " latte ", 1));
        System.out.println(pedido.registrar("Ana", "espresso", 3));
        System.out.println(pedido.registrar("Carlos", "Coado", 1));
        System.out.println(pedido.registrar("  ", "Mocha", 1));
        System.out.println(pedido.registrar("Bia", "Latte", 0));
        System.out.println(pedido.registrar("BIA", "latte", 1));

        System.out.println(pedido.totalDe("ESPRESSO"));
        System.out.println(pedido.totalDe("mocha"));
        System.out.println(pedido.totalGeral());
        System.out.println(pedido.maisVendido());
        System.out.println(pedido.clientesUnicos());
        System.out.println(pedido.cafesVendidos());
        System.out.println(pedido.relatorio());
        pedido.cafesVendidos().clear();
        System.out.println(pedido.cafesVendidos());

        RegistroVendas pedido2 = new RegistroVendas();
        System.out.println(pedido2.relatorio());

        // Teste extra 1: uma venda só
        RegistroVendas teste1 = new RegistroVendas();
        teste1.registrar("Ana", "coado", 1);
        System.out.println("teste1: " + teste1.totalDe("coado") + " " + teste1.totalGeral());
// esperado: teste1: 1 1

// Teste extra 2: o mesmo café duas vezes, e três clientes diferentes
        RegistroVendas teste2 = new RegistroVendas();
        teste2.registrar("Ana", "latte", 1);
        teste2.registrar("Bia", "latte", 1);
        teste2.registrar("Caio", "mocha", 1);
        System.out.println("teste2: " + teste2.totalDe("latte") + " " + teste2.totalGeral() + " " + teste2.clientesUnicos());
// esperado: teste2: 2 3 3

// Teste extra 3: o mesmo café com maiúscula diferente
        RegistroVendas teste3 = new RegistroVendas();
        teste3.registrar("Ana", "espresso", 1);
        teste3.registrar("Bia", "Espresso", 1);
        System.out.println("teste3: " + teste3.totalDe("espresso"));
// esperado: teste3: 2  (hoje estoura com NullPointerException)
    }
}
