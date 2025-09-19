import javax.swing.*;

public class Guitarra extends Instrumento {
    private int numCuerdas;

    @Override
    public void tocar() {
        System.out.println("Toca la Guitarra");
    }
}
