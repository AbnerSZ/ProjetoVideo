package ProjetoFinal;

public class User extends Pessoa {

    private String login;
    private int totAssistindo;

    public User(String nome, int idade, String sexo, String login) {
        super(nome, idade, sexo);
        this.login = login;
        this.totAssistindo = 0;
    }

    public void viuMaisUm() {
        this.totAssistindo++;
        this.ganharExp(1.0); // Cada vídeo assistido dá 1 ponto de experiência
    }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public int getTotAssistindo() { return totAssistindo; }
    public void setTotAssistindo(int totAssistindo) { this.totAssistindo = totAssistindo; }

    @Override
    public String toString() {
        return super.toString() + " User [login=" + login + ", totAssistindo=" + totAssistindo + "]";
    }
}
