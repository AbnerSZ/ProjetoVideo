package ProjetoFinal;

public class ProjetoVideo {
    public static void main(String[] args) {

        Video v[] = new Video[3];
        v[0] = new Video("Aula 1 de POO");
        v[1] = new Video("Aula 12 de Java");
        v[2] = new Video("Aula 10 de Python");

        User g[] = new User[2];
        g[0] = new User("Jubileu", 22, "M", "Juba");
        g[1] = new User("Carol", 18, "F", "carolina");

        Visualizacao vis[] = new Visualizacao[5];

        // Jubileu assiste Python
        vis[0] = new Visualizacao(g[0], v[2]);
        vis[0].avaliar();
        System.out.println(vis[0]);

        // Jubileu assiste Java
        vis[1] = new Visualizacao(g[0], v[1]);
        vis[1].avaliar(87);
        System.out.println(vis[1]);
    }
}
