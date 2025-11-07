public class MainProdructo {
    public static void main(String[] args) {
        Electronico electronico = new Electronico("Lavadora", 3000, 40, 5);
        Alimento alimento = new Alimento("Leche", 2.56, 50, "8/12/2025");

        System.out.println("Informacion del electronico");
        System.out.println("===============================");
        electronico.mostrarInfo();
        System.out.println("Informacion del alimento");
        System.out.println("===============================");
        alimento.mostrarInfo();
    }
}
