public class Pedido {
    private ItemCardapio[] itens;
    private int contador = 0;

    public Pedido(int capacidade) {
        this.itens = new ItemCardapio[capacidade];
    }

    public boolean adicionar(ItemCardapio item) {
        if (item == null || contador == itens.length) {
            return false;
        }
        itens[contador] = item;
        contador++;
        return true;
    }

    public int valorTotal() {
        int total = 0;
        for (int i = 0; i < contador; i++) {
            total = total + itens[i].preco();
        }
        return total;
    }

    public void listar() {
        for (int i = 0; i < contador; i++) {
            System.out.println(itens[i]);
            System.out.println("==============");
        }
    }
}
