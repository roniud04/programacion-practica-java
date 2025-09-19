public class Tambor extends Instrumento{
    private String material;
    private String tipo;

    @Override
    public void tocar() {
        System.out.println("Toca el tambor");
    }
}
