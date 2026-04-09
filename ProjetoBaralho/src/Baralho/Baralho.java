package Baralho;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class Baralho {
    List<Carta> cartas = new ArrayList<>();

    public Baralho() {
        montar();
    }

    private void montar() {
        for (Naipe naipe : Naipe.values()) {
            for (Valor valor : Valor.values()) {
                Carta carta = new Carta(naipe, valor);
                cartas.add(carta);
            }
        }
    }

    public void embaralhar(){
        List<Integer> indicesDisponiveis = new ArrayList<>();
        for (int i = 0; i < 52; i++)  {
           indicesDisponiveis.add(i);
        }

        List<Carta> cartasTemporarias = new ArrayList<>();

        RandomGenerator gerador = RandomGenerator.of("L128X1024MixRandom");

        for (int i = 0; i < 52; i++) {
            int indiceAleatorio = gerador.nextInt(0, indicesDisponiveis.size());

            Carta cartaAleatoria = cartas.get(indicesDisponiveis.get(indiceAleatorio));
            cartasTemporarias.add(cartaAleatoria);

            indicesDisponiveis.remove(indiceAleatorio);
        }

        cartas = new ArrayList<>(cartasTemporarias);
    }

    public void exibir(int quantidadePorLinha) {
        int index = 0;

        for (Carta carta : cartas) {
            if (index++ == cartas.size() - 1)  {
                System.out.print(carta);
                continue;
            }
            System.out.print(carta + ", ");

            if (index % quantidadePorLinha == 0) System.out.println();
        }
    }
}
