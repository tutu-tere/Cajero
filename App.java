import clases.Cajero;

public class App {
  public static void main(String[] args) {
    System.out.println("Prueba metodo retirar dinero");
    System.out.println(Cajero.retirarDinero(1500));
    System.out.println(Cajero.retirarDinero(9500));

    System.out.println("\nPrueba pagar factura");
    System.out.println(Cajero.pagarFactura(30000, 15000));
    System.out.println(Cajero.pagarFactura(15000, 15000));
    System.out.println(Cajero.pagarFactura(20000, 25000));

    System.out.println("\nPrueba cambiar billetes");
    System.out.println(Cajero.cambiarBilletes(3000, 50));
    System.out.println(Cajero.cambiarBilletes(1300, 1000));

    System.out.println(Cajero.totalDeBilletesYMonedas(3723));

    System.out.println(Cajero.totalDeBilletesYMonedas2(3723));
  }
}
