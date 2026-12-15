public class Cappuccino extends ItemCardapio {

    public Cappuccino(String nome, int precoBase) {
        super(nome, precoBase);
    }

    @Override
    public int preco() {
        return getPrecoBase() + 3;
    }
}
