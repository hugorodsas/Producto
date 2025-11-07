public class Electronico extends Producto {
    private int garantia;

    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
        this.garantia = garantia;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Garantia: " + garantia + " años");
    }
}
