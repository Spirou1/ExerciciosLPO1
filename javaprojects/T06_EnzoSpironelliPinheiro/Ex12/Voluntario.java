package Ex12;

public class Voluntario extends Pessoa {
    private String horario;
    private String atividadePrincipal;

    public Voluntario(String nome, String endereco, int idade, String horario, String atividadePrincipal) {
        super(nome, endereco, idade);
        this.horario = horario;
        this.atividadePrincipal = atividadePrincipal;
    }

    public String getHorario() {
        return this.horario;
    }

    public String getAtividaePrincipal() {
        return this.atividadePrincipal;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void setAtividadePrincipal(String atividadePrincipal) {
        this.atividadePrincipal = atividadePrincipal;
    }
}
