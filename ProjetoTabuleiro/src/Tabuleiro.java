import java.util.random.RandomGenerator;

public class Tabuleiro {
    public int linhas;
    public int colunas;
    private int[][] tabuleiro;

    public Tabuleiro(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.tabuleiro = new int[linhas][colunas];
    }

    public void randomizar(RandomGenerator gerador, int origem, int limite) {
        for (int l = 0; l < linhas; l++) {
            for (int c = 0; c < colunas; c++) {
//                tabuleiro[l][c] = gerador.nextInt(origem, limite);
                tabuleiro[l][c] = 1;
            }
        }
    }

    public void imprimirTabuleiro() {
        System.out.print("__");
        System.out.println("_____".repeat(colunas));

        for (int linha = 0; linha < linhas; linha++) {
            for (int coluna = 0; coluna < colunas; coluna++) {
                String celulaFormatada = String.format("%3s", tabuleiro[linha][coluna]);

                if (coluna + 1 == colunas) {
                    System.out.print(celulaFormatada + " |\n");
                    break;
                }

                System.out.print((coluna == 0 ? "| " : "") + celulaFormatada + ", ");
            }
        }

        System.out.print("-----".repeat(colunas));
        System.out.println("--");
    }

    public int obter(int linha, int coluna) {
        if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
            throw new IndexOutOfBoundsException("Indexação fora do limite");
        }

        return tabuleiro[linha][coluna];
    }
}
