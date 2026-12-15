public class Main {

    public static void main(String[] args) {
        ItemCardapio item1 = new Espresso("Espresso", 6);
        ItemCardapio item2 = new Cappuccino("Cappuccino", 8);
        ItemCardapio item3 = new Combo("Combo", 20);

        Pedido pedido1 = new Pedido(4);
        pedido1.adicionar(item1);
        pedido1.adicionar(item2);
        pedido1.adicionar(item3);

        pedido1.listar();
        System.out.println("Valor total: " + pedido1.valorTotal());
    }
}
