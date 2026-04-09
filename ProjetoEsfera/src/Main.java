void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Informe o valor do raio da esfera (cm): ");
    float raio = Float.parseFloat(scanner.nextLine());

    Esfera esfera = new Esfera(raio);

    System.out.printf("Raio: %.1f cm\n", esfera.getRaio());
    System.out.printf("Volume: %.1f cm²", esfera.getVolume());
}