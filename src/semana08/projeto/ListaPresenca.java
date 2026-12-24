package semana08.projeto;

import java.util.ArrayList;

public class ListaPresenca {

    private final String nomeCulto;
    private final ArrayList<Membro> membros;

    public ListaPresenca(String nomeCulto) {
        this.nomeCulto = nomeCulto;
        this.membros = new ArrayList<>();
    }


    public int total() {
        return membros.size();
    }

    public boolean registrar(String nomeDigitado) {
        
        if (nomeDigitado == null || nomeDigitado.isBlank()) {
            return false;
        }

        Membro novo = new Membro(nomeDigitado);

        if (membros.contains(novo)) {
            return false;
        }

        membros.add(novo);
        return true;
    }

    public int contarComInicial(char letra) {
        int totalInicial = 0;
        for (Membro m : membros) {

            char inicial = m.getNome().charAt(0);
            if (Character.toLowerCase(inicial) == Character.toLowerCase(letra)) {
                totalInicial++;
            }
        }

        return totalInicial;
    }

    public String relatorio() {
        StringBuilder sb = new StringBuilder();
        boolean primeiro = true;
        sb.append(nomeCulto).append(": ");
        for (Membro m : membros) {
            if (!primeiro) {
                sb.append(", ");
            }
            sb.append(m.getNome());
            primeiro = false;
        }

        return sb.toString();
    }


}
