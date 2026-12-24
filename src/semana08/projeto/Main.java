package semana08.projeto;

public class Main {

    public static void main(String[] args) {
        ListaPresenca culto = new ListaPresenca("Culto de Domingo");

        System.out.println(culto.registrar("Ana Paula"));
        System.out.println(culto.registrar("  ana paula"));
        System.out.println(culto.registrar("    "));
        System.out.println(culto.registrar("André"));
        System.out.println(culto.registrar("Carlos"));
        System.out.println(culto.total());
        System.out.println(culto.contarComInicial('a'));
        System.out.println(culto.relatorio());

    }
}
