public class Espresso extends ItemCardapio {

    public Espresso(String nome, int precoBase) {
        super(nome, precoBase);
    }

    @Override
    public int preco() {
        return getPrecoBase();
    }
}
