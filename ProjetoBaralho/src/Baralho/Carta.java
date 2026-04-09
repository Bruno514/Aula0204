package Baralho;

public class Carta {
    private Naipe naipe;
    private Valor valor;

    Carta(Naipe naipe, Valor valor) {
        this.naipe = naipe;
        this.valor = valor;
    }

    public Valor getValor() {
        return valor;
    }

    public void setValor(Valor valor) {
        this.valor = valor;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    public void setNaipe(Naipe naipe) {
        this.naipe = naipe;
    }

    @Override
    public String toString() {
        String simboloNaipe = switch (naipe) {
            case PAUS -> {
                yield "♣";
            }
            case COPAS -> {
                yield "♡";
            }
            case ESPADAS -> {
                yield "♠";
            }
            case OUROS -> {
                yield "♢";
            }
        };

        return String.format("%8s", simboloNaipe + " " + valor);
    }
}
