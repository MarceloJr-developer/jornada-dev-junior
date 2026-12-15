public abstract class ItemCardapio {
    private final String nome;
    private final int precoBase;

    public ItemCardapio(String nome, int precoBase) {
        if (nome == null || nome.isEmpty() || precoBase < 0) {
            throw new IllegalArgumentException("DADOS INVALIDOS");
        }
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

    public int getPrecoBase() {
        return precoBase;
    }

    public abstract int preco();

    @Override
    public String toString() {
        return getNome() + " - R$ " + preco();
    }
}
