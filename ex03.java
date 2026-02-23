import java.util.Arrays;

public class Exercicio3 {
    static int[] di = {-1, 0, 1, 0}; 
    static int[] dj = {0, 1, 0, -1};
    static char[][] labirinto = {
        {' ', '*', '*', '*', '*'},
        {'*', '.', '*', '.', 'S'},
        {'*', '.', '.', '.', '*'},
        {'*', '*', 'E', '*', '*'},
        {' ', '*', '*', '*', '*'}
    }; 

    static boolean resolver(int i, int j, int fi, int fj, char[][] vis) {
        if (i < 0 || i >= labirinto.length || j < 0 || j >= labirinto[0].length || labirinto[i][j] == '*' || vis[i][j] == 'X') return false;
        vis[i][j] = '*';
        if (i == fi && j == fj) return true;

        for (int d = 0; d < 4; d++) {
            if (resolver(i + di[d], j + dj[d], fi, fj, vis)) return true;
        }
        vis[i][j] = ' '; 
        return false;
    }

    public static void main(String[] args) {
        int ei = -1, ej = -1, si = -1, sj = -1;
        for (int i = 0; i < labirinto.length; i++) {
            for (int j = 0; j < labirinto[i].length; j++) {
                if (labirinto[i][j] == 'E') { ei = i; ej = j; }
                if (labirinto[i][j] == 'S') { si = i; sj = j; }
            }
        }
        char[][] vis = new char[labirinto.length][labirinto[0].length];
        for (char[] row : vis) Arrays.fill(row, ' ');

        if (resolver(ei, ej, si, sj, vis)) {
            for (char[] row : vis) System.out.println(new String(row));
        } else {
            System.out.println("Labirinto sem saída.");
        }
    }
}
