package clases;

import java.util.Date;

public class Cajero {

  // Metodo retirar dinero
  public static String retirarDinero(double cantidad) {
    if (cantidad > 8000) {
      return "Estás tratando de retirar mucho dinero, el límite es $8000.";
    } else {
      return "Retiraste exitosamente la cantidad de $" + cantidad;
    }
  }
  // Metodo pagar factura

  public static String pagarFactura(double total, double pago) {
    Date fechaActual = new Date();

    if (pago < total) {
      double faltante = total - pago;
      return "El día de " + fechaActual + " pagaste $" + pago + ", aún te hacen falta $" + faltante;
    } else if (pago == total) {
      return "Gracias por tu pago completo el día de: $" + fechaActual;
    } else {
      double cambio = pago - total;
      return "Gracias por tu pago el día de " + fechaActual + ", tu cambio es de " + cambio;
    }
  }

  // Metodo cambiar billetes
  public static boolean cambiarBilletes(int total, int denominacion) {
    if (total % denominacion == 0) {
      return true;
    } else {
      return false;
    }
  }

  // Metodo total de billetes y monedas
  public static String totalDeBilletesYMonedas(int cantidad) {
    String resultado = "";

    // Billetes de 500
    if (cantidad >= 500) {
      int billetes500 = cantidad / 500;
      cantidad -= billetes500 * 500;

      if (billetes500 == 1) {
        resultado += billetes500 + " billete de 500.";
      } else {
        resultado += billetes500 + " billetes de 500";
      }
    }
    // Billetes de 200
    if (cantidad >= 200) {
      int billetes200 = cantidad / 200;
      cantidad -= billetes200 * 200;

      if (billetes200 == 1) {
        resultado += billetes200 + " billete de 200.";
      } else {
        resultado += billetes200 + " billetes de 200";
      }
    }

    // Billetes de 100
    if (cantidad >= 100) {
      int billetes100 = cantidad / 100;
      cantidad -= billetes100 * 100;

      if (billetes100 == 1) {
        resultado += billetes100 + " billete de 100.";
      } else {
        resultado += billetes100 + " billetes de 100";
      }
    }

    // Billetes de 50
    if (cantidad >= 50) {
      int billetes50 = cantidad / 50;
      cantidad -= billetes50 * 50;

      if (billetes50 == 1) {
        resultado += billetes50 + " billete de 50.";
      } else {
        resultado += billetes50 + " billetes de 50";
      }
    }

    // Billetes de 20
    if (cantidad >= 20) {
      int billetes20 = cantidad / 20;
      cantidad -= billetes20 * 20;

      if (billetes20 == 1) {
        resultado += billetes20 + " billete de 20.";
      } else {
        resultado += billetes20 + " billetes de 20";
      }
    }

    // monedas de 10
    if (cantidad >= 10) {
      int monedas10 = cantidad / 10;
      cantidad -= monedas10 * 10;

      if (monedas10 == 1) {
        resultado += monedas10 + " moneda de 10.";
      } else {
        resultado += monedas10 + " monedas de 10";
      }
    }

    // monedas de 5
    if (cantidad >= 5) {
      int monedas5 = cantidad / 5;
      cantidad -= monedas5 * 5;
      if (monedas5 == 1) {
        resultado += monedas5 + " moneda de 5.";
      } else {
        resultado += monedas5 + " monedas de 5.";
      }
    }
    // Monedaas de 2
    if (cantidad >= 2) {
      int monedas2 = cantidad / 2;
      cantidad -= monedas2 * 2;
      if (monedas2 == 1) {
        resultado += monedas2 + " monedaa de 2.";
      } else {
        resultado += monedas2 + " monedas de 2. ";
      }
    }
    if (cantidad >= 1) {
      if (cantidad == 1) {
        resultado += cantidad + "moneda de 1";
      } else {
        resultado += cantidad + "monedas de 1";
      }
    }
    return resultado;
  }

  public static String totalDeBilletesYMonedas2(int cantidad) {
    String resultado = "";

    int[] billetes = { 500, 200, 50, 20 };
    int[] monedas = { 10, 5, 2, 1 };

    for (int billete : billetes) {
      if (cantidad >= billete) {
        int numBilletes = cantidad / billete;
        cantidad = cantidad % billete;

        String texto = (numBilletes == 1) ? "billete" : "billetes";
        resultado += numBilletes + " " + texto + " de " + billete;
      }
    }

    for (int moneda : monedas) {
      if (cantidad >= moneda) {
        int numMonedas = cantidad / moneda;
        cantidad = cantidad % moneda;

        String texto = (numMonedas == 1) ? "moneda" : "monedas";
        resultado += numMonedas + " " + texto + " de " + moneda;
      }
    }
    return resultado;
  }
}