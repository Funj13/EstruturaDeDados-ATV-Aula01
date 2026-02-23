import java.util.*;

class Operacao {
    String tipo;
    String texto; 
    int n; 

    public Operacao(String tipo, String texto, int n) {
        this.tipo = tipo;
        this.texto = texto;
        this.n = n;
    }
}

class Pilha<T> {
    private List<T> elementos = new ArrayList<>();

    public void push(T elem) { elementos.add(elem); }
    public T pop() { return elementos.remove(elementos.size() - 1); }
    public T peek() { return elementos.get(elementos.size() - 1); }
    public boolean isEmpty() { return elementos.isEmpty(); }
}

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String textoAtual = "";
        Pilha<Operacao> pilhaDesfazer = new Pilha<>();
        Pilha<Operacao> pilhaRefazer = new Pilha<>();

        while (sc.hasNextLine()) {
            String linha = sc.nextLine().trim();
            if (linha.equals("SAIR")) break;

            String[] partes = linha.split(" ", 2);
            String cmd = partes[0];

            if (cmd.equals("INSERIR")) {
                String txt = partes[1];
                pilhaRefazer.clear(); 
                pilhaDesfazer.push(new Operacao("INSERIR", txt, 0));
                textoAtual += txt;
            } else if (cmd.equals("REMOVER")) {
                int n = Integer.parseInt(partes[1]);
                pilhaRefazer.clear();
                String removido = textoAtual.substring(Math.max(0, textoAtual.length() - n));
                textoAtual = textoAtual.substring(0, Math.max(0, textoAtual.length() - n));
                pilhaDesfazer.push(new Operacao("REMOVER", removido, n));
            } else if (cmd.equals("DESFAZER")) {
                if (!pilhaDesfazer.isEmpty()) {
                    Operacao op = pilhaDesfazer.pop();
                    pilhaRefazer.push(op);
                    if (op.tipo.equals("INSERIR")) {
                        textoAtual = textoAtual.substring(0, textoAtual.length() - op.texto.length());
                    } else {
                        textoAtual += op.texto;
                    }
                }
            } else if (cmd.equals("REFAZER")) {
                if (!pilhaRefazer.isEmpty()) {
                    Operacao op = pilhaRefazer.pop();
                    pilhaDesfazer.push(op);
                    if (op.tipo.equals("INSERIR")) {
                        textoAtual += op.texto;
                    } else {
                        textoAtual = textoAtual.substring(0, textoAtual.length() - op.n);
                    }
                }
            } else if (cmd.equals("IMPRIMIR")) {
                System.out.println(textoAtual);
            }
        }
        sc.close();
    }
}
