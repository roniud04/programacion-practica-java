//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Instrumento[] instrumentos = new Instrumento[3];

        instrumentos[0] = new Guitarra();
        instrumentos[1] = new Piano();
        instrumentos[2] = new Tambor();

        for (Instrumento instrumento : instrumentos) {
            instrumento.tocar();
        }
    }
}