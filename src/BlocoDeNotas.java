import java.util.ArrayList;

public class BlocoDeNotas {
    private ArrayList<Anotacao> anotacoes;

    public BlocoDeNotas() {
        this.anotacoes = new ArrayList<>();
    }

    public void adicionarAnotacao(String texto) {
        int novoId = anotacoes.size() + 1;
        Anotacao anotacao = new Anotacao(novoId, texto);
        anotacoes.add(anotacao);

    }

    public void editarAnotacao(int id, String novoTexto) {
        for (Anotacao a : anotacoes) {
            if (a.getId() == id) {
                a.setTexto(novoTexto);
            }
        }
    }

    public void deletarAnotacao(int id) {
        for (Anotacao a : anotacoes) {
            if (a.getId() == id) {
                a.deletar();
            }
        }
    }

    public ArrayList<Anotacao> buscar(String textoBusca) {
        ArrayList<Anotacao> resultado = new ArrayList<>();
        for (Anotacao a : anotacoes) {
            if (!a.isDeletada() && a.getTexto().contains(textoBusca)) {
                resultado.add(a);
            }
        }
        return resultado;

    }

    public ArrayList<Anotacao> listar() {
        ArrayList<Anotacao> resultado = new ArrayList<>();
        for (Anotacao a : anotacoes) {
            if (!a.isDeletada()) {
                resultado.add(a);

            }
        }
        return resultado;

    }

}
