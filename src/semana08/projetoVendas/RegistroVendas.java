package semana08.projetoVendas;


import java.util.*;

public class RegistroVendas {

    private final Map<String, Integer> cafes = new LinkedHashMap<>();
    private final Set<String> clientes = new HashSet<>();

    private String padronizar(String texto) {
        return texto.toLowerCase().trim();
    }


    public boolean registrar(String cliente, String cafe, int quantidade) {

        if (cliente == null || cliente.trim().isBlank() || cafe == null || cafe.trim().isBlank() || quantidade <= 0) {
            return false;
        }

        cafe = padronizar(cafe);
        cliente = padronizar(cliente);

        quantidade = quantidade + cafes.getOrDefault(cafe, 0);
        clientes.add(cliente);
        cafes.put(cafe, quantidade);
        return true;

    }

    public int totalDe(String cafe) {
        return cafes.getOrDefault(padronizar(cafe), 0);

    }

    public int totalGeral() {
        int total = 0;

        for (int quat : cafes.values()) {
            total += quat;
        }

        return total;
    }

    public String maisVendido() {

        int quantXicaras = 0;
        String nome = "nenhum";

        for (Map.Entry<String, Integer> m : cafes.entrySet()) {
            if (m.getValue() > quantXicaras) {
                nome = m.getKey();
                quantXicaras = m.getValue();
            }
        }
        return nome;
    }


    public int clientesUnicos() {

        return clientes.size();
    }

    public Set<String> cafesVendidos() {
        Set<String> cafesVendidos = new TreeSet<>();

        for (String cafe : cafes.keySet()) {
            cafesVendidos.add(cafe);
        }

        return cafesVendidos;
    }

    public String relatorio() {

        if (cafes.size() == 0) {
            return "";
        }


        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, Integer> entry : cafes.entrySet()) {
            if (sb.length() > 0) {
                sb.append(" | ");
            }
            sb.append(entry.getKey()).append(": ").append(entry.getValue());
        }

        return sb.toString();


    }

}


