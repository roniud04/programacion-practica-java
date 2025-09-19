public class Piano extends Instrumento{
    private int numTeclas;
    private String tipo;

    @Override
    public void tocar() {
        System.out.println("Toca el Piano");
    }
}
