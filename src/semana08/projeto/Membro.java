package semana08.projeto;

import java.util.Objects;

public class Membro {

    private final String nome;
    private final String chave;

    public String getNome() {
        return nome;
    }

    public Membro(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("NOME INVALIDO");
        }
        nome = nome.trim();
        this.nome = nome;
        chave = nome.toLowerCase();
    }

    @Override
    public String toString() {
        return getNome();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Membro outro)) {
            return false;
        }

        return chave.equals(outro.chave);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chave);
    }
}
