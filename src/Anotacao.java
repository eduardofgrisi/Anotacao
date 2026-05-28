import java.time.LocalDate;

public class Anotacao {
    private String texto;
    private int id;
    private LocalDate data;
    private boolean deletada;

    public Anotacao (int id, String texto){
        this.id =  id;
        this.texto = texto;
        this.data = LocalDate.now();
        this.deletada = false;

    }

    public int getId() {
        return id;

    }

    public String getTexto() {
        return texto;

    }

    public void setTexto(String texto) {
        this.texto = texto;

    }

    public LocalDate getData() {
        return data;

    }

    public boolean isDeletada() {
        return deletada;

    }

    public void deletar() {
        this.deletada = true;

    }
}
