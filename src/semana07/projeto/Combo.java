public class Combo extends ItemCardapio {

    public Combo(String nome, int precoBase) {
        super(nome, precoBase);
    }

    private int valorDesconto() {
        double valorFinal = getPrecoBase() - getPrecoBase() * 0.10;
        int inteiro = (int) Math.round(valorFinal);
        return inteiro;
    }

    @Override
    public int preco() {
        return valorDesconto();
    }
}
