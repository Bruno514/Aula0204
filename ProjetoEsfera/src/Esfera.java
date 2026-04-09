public class Esfera {
    private float raio;
    private float volume;

    public Esfera(float raio) {
        this.raio = raio;
        this.volume = calcularVolume();
    }

    private float calcularVolume() {
        return (float) (4.0 / 3.0 * Math.PI * Math.pow(raio, 3));
    }

    public float getRaio() {
        return raio;
    }

    public void setRaio(float raio) {
        this.raio = raio;
        this.volume = calcularVolume();
    }

    public float getVolume() {
        return volume;
    }
}
