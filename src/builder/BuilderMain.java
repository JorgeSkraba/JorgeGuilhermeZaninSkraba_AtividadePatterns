import builder.Computador;
import builder.ComputadorBuilder;

void main() {


    Computador computador = new ComputadorBuilder()
            .processador("Intel")
            .memoriaRam(8)
            .armazenamento(256)
            .build();
    System.out.println(computador.toString());

    Computador computadorGamer = new ComputadorBuilder()
            .processador("AMD")
            .memoriaRam(32)
            .armazenamento(1000)
            .placaDeVideo("RTX4090")
            .build();
    System.out.println(computadorGamer.toString());
}