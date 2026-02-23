import java.util.Scanner;

class Musica {
    String titulo;
    String artista;
    Musica proxima;

    public Musica(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }
}

class Playlist {
    Musica cabeca;

    void adicionar(String titulo, String artista) {
        Musica nova = new Musica(titulo, artista);
        if (cabeca == null) {
            cabeca = nova;
        } else {
            Musica temp = cabeca;
            while (temp.proxima != null) temp = temp.proxima;
            temp.proxima = nova;
        }
    }

    boolean remover(String titulo) {
        if (cabeca == null) return false;
        if (cabeca.titulo.equals(titulo)) {
            cabeca = cabeca.proxima;
            return true;
        }
        Musica temp = cabeca;
        while (temp.proxima != null && !temp.proxima.titulo.equals(titulo)) {
            temp = temp.proxima;
        }
        if (temp.proxima != null) {
            temp.proxima = temp.proxima.proxima;
            return true;
        }
        return false;
    }

    void buscar(String titulo) {
        Musica temp = cabeca;
        while (temp != null) {
            if (temp.titulo.equals(titulo)) {
                System.out.println("Artista: " + temp.artista);
                return;
            }
            temp = temp.proxima;
        }
        System.out.println("Música não encontrada.");
    }

    void listar() {
        if (cabeca == null) {
            System.out.println("Playlist vazia.");
            return;
        }
        Musica temp = cabeca;
        while (temp != null) {
            System.out.println(temp.titulo + " - " + temp.artista);
            temp = temp.proxima;
        }
    }
}

public class Exercicio4 {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n1. Adicionar música\n2. Remover música\n3. Buscar música\n4. Listar\n5. Sair");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Título: ");
                    String tit = sc.nextLine();
                    System.out.print("Artista: ");
                    String art = sc.nextLine();
                    playlist.adicionar(tit, art);
                    break;
                case 2:
                    System.out.print("Título a remover: ");
                    playlist.remover(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Título a buscar: ");
                    playlist.buscar(sc.nextLine());
                    break;
                case 4:
                    playlist.listar();
                    break;
            }
        } while (op != 5);
        sc.close();
    }
}
