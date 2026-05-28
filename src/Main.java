public class Main {
    public static void main(String[] args) {
        BlocoDeNotas bloco = new BlocoDeNotas();

        bloco.adicionarAnotacao("Estudar Java hoje");
        bloco.adicionarAnotacao("Comprar pão e leite");
        bloco.adicionarAnotacao("Ligar para o médico");

        System.out.println("=== TODAS AS ANOTAÇÕES ===");
        for (Anotacao a : bloco.listar()) {
            System.out.println(a.getId() + " | " + a.getData() + " | " + a.getTexto());
        }

        bloco.editarAnotacao(1, "Estudar Java e ArrayList");

        bloco.deletarAnotacao(2);

        System.out.println("\n=== APÓS DELETAR ANOTAÇÃoOo 2 ===");
        for (Anotacao a : bloco.listar()) {
            System.out.println(a.getId() + " | " + a.getData() + " | " + a.getTexto());
        }

        System.out.println("\n=== BUSCA: 'Java' ===");
        for (Anotacao a : bloco.buscar("Java")) {
            System.out.println(a.getId() + " | " + a.getTexto());
        }
    }
}