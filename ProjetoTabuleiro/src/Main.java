import java.util.Scanner;
import java.util.random.RandomGenerator;

int lerValor(int valorMinimo, int valorMaximo) {
    Scanner scanner = new Scanner(System.in);
    System.out.printf("\nInforme um outro número entre %d e %d: ", valorMinimo, valorMaximo);
    int valor = Integer.parseInt(scanner.nextLine());

    while (valor < valorMinimo || valor > valorMaximo) {
        System.out.printf("\nNúmero informado deve estar um entre %d e %d: ", valorMinimo, valorMaximo);
        valor = Integer.parseInt(scanner.nextLine());
    }

    return valor;
}

void main()  {
    Tabuleiro tabuleiro = new Tabuleiro(10, 10);
    GerenciadorJogo gerenciadorJogo = new GerenciadorJogo(tabuleiro);

    RandomGenerator gerador = RandomGenerator.of("L64X128MixRandom");
    tabuleiro.randomizar(gerador, 1, 101);

    Scanner scanner = new Scanner(System.in);

    boolean continuar = true;

    System.out.println("Como jogar:");
    System.out.println("\tSerá gerado um tabuleiro 10x10 com números aleatórios entre 1 e 100");
    System.out.println("\tVocê deverá informar 2 números");
    System.out.println("\tPara qualquer número digitado que for encontrado no tabuleiro, você ganha R$ 1000,00");
    System.out.println("\tSe um dos números digitados aparacer mais de 3 vezes, você fica com o prêmio\n");
    System.out.print("Deseja iniciar o jogo? (S)im / (N)ão: ");
    String resposta = scanner.nextLine().toLowerCase();
    continuar = resposta.equals("sim") || resposta.charAt(0) == 's';

    while (continuar) {
        int valor1 = lerValor(1, 100);
        int valor2 = lerValor(1, 100);

        gerenciadorJogo.verificarResultados(valor1, valor2);

        System.out.print("\nDeseja jogar novamente? (S)im / (N)ão: ");
        resposta = scanner.nextLine().toLowerCase();
        continuar = resposta.equals("sim") || resposta.charAt(0) == 's';
    }
}
