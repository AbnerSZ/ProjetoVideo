package ProjetoFinal;

public class Video implements AcoesVideo {

    private String titulo;
    private double avaliacao;
    private int views;
    private int curtidas;
    private boolean reproduzindo;

    // Métodos Especiais
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public double getAvaliacao() { return avaliacao; }

    public void setAvaliacao(double avaliacao) {
        if (this.views > 0) {
            this.avaliacao = (this.avaliacao * (this.views - 1) + avaliacao) / this.views;
        } else {
            this.avaliacao = avaliacao;
        }
    }

    public int getViews() { return views; }
    public void setViews(int views) { this.views = views; }

    public int getCurtidas() { return curtidas; }
    public void setCurtidas(int curtidas) { this.curtidas = curtidas; }

    public boolean isReproduzindo() { return reproduzindo; }
    public void setReproduzindo(boolean reproduzindo) { this.reproduzindo = reproduzindo; }

    // Construtor
    public Video(String titulo) {
        this.titulo = titulo;
        this.avaliacao = 1.0;
        this.views = 0;
        this.curtidas = 0;
        this.reproduzindo = false;
    }

    // Métodos da interface
    @Override
    public void play() { this.reproduzindo = true; }

    @Override
    public void pause() { this.reproduzindo = false; }

    @Override
    public void like() { this.curtidas++; }

    @Override
    public String toString() {
        return "Video [titulo=" + titulo + ", avaliacao=" + avaliacao + ", views=" + views +
                ", curtidas=" + curtidas + ", reproduzindo=" + reproduzindo + "]";
    }
}
