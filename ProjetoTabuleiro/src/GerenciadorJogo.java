public class GerenciadorJogo {
    private Tabuleiro tabuleiro;

    public GerenciadorJogo(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
    }

    public void verificarResultados(int valor1, int valor2) {
        int ocorrenciasValor1 = 0;
        int ocorrenciasValor2 = 0;

        double premio = 0;

        for (int l = 0; l < tabuleiro.linhas; l++) {
            for (int c = 0; c < tabuleiro.colunas; c++) {
                int celula = tabuleiro.obter(l, c);

                if (celula == valor1) {
                    ocorrenciasValor1 += 1;
                    premio += 1000;
                }
                else if (celula == valor2) {
                    ocorrenciasValor2 += 1;
                    premio += 1000;
                }
            }
        }

        tabuleiro.imprimirTabuleiro();

        System.out.println("\nRESULTADOS:");
        System.out.printf("\tQuantidade de '%d' encontrados: %d\n", valor1, ocorrenciasValor1);
        System.out.printf("\tQuantidade de '%d' encontrados: %d\n", valor2, ocorrenciasValor2);

        if (ocorrenciasValor1 >= 3 || ocorrenciasValor2 >= 3) {
            System.out.printf("\nParabéns! Você acaba de ganhar R$ %.2f!\n", premio);
        } else {
            System.out.println("\nInfelizmente não foi dessa vez. Mais sorte na próxima vez!\n");
        }
    }
}
