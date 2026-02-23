import java.util.Scanner;
import java.util.LinkedList;
import java.util.Queue;

class TrabalhoImpresso {
    int idAluno;
    String nomeArquivo;
    int numPaginas;

    public TrabalhoImpresso(int idAluno, String nomeArquivo, int numPaginas) {
        this.idAluno = idAluno;
        this.nomeArquivo = nomeArquivo;
        this.numPaginas = numPaginas;
    }

    @Override
    public String toString() {
        return "ID: " + idAluno + ", Arquivo: " + nomeArquivo + ", Páginas: " + numPaginas;
    }
}

public class Exercicio1 {
    public static void main(String[] args) {
        Queue<TrabalhoImpresso> fila = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n1. Adicionar trabalho\n2. Imprimir próximo\n3. Exibir fila\n4. Sair");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("ID Aluno: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome arquivo: ");
                    String arquivo = sc.nextLine();
                    System.out.print("Páginas: ");
                    int pag = sc.nextInt();
                    fila.add(new TrabalhoImpresso(id, arquivo, pag));
                    System.out.println("Adicionado!");
                    break;
                case 2:
                    if (fila.isEmpty()) {
                        System.out.println("Fila vazia!");
                    } else {
                        System.out.println("Imprimindo: " + fila.poll());
                    }
                    break;
                case 3:
                    if (fila.isEmpty()) {
                        System.out.println("Fila vazia!");
                    } else {
                        System.out.println("Fila: " + fila);
                    }
                    break;
            }
        } while (op != 4);
        sc.close();
    }
}
