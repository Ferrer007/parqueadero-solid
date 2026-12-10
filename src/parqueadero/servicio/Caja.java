package parqueadero.servicio;

import java.util.Locale;

public class Caja {

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;
    private int consecutivoNequi = 1000;

    public double registrarPago(String medioPago, double valor) {
        switch (medioPago) {
            case "EFECTIVO":
                totalEfectivo = totalEfectivo + valor;
                break;

            case "TARJETA":
                valor = valor + (valor * 0.03);
                totalTarjeta = totalTarjeta + valor;
                break;

            case "NEQUI":
                consecutivoNequi++;
                totalNequi = totalNequi + valor;
                break;

            default:
                return -1;
        }

        return valor;
    }

    public String obtenerReferencia(String medioPago) {
        if (medioPago.equals("NEQUI")) {
            return "NEQUI-" + consecutivoNequi;
        }

        return "";
    }

    public void cerrarCaja() {
        double total = totalEfectivo + totalTarjeta + totalNequi;

        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + String.format(Locale.ROOT, "$%,.0f", totalEfectivo).replace(',', '.'));
        System.out.println("Tarjeta:  " + String.format(Locale.ROOT, "$%,.0f", totalTarjeta).replace(',', '.'));
        System.out.println("Nequi:    " + String.format(Locale.ROOT, "$%,.0f", totalNequi).replace(',', '.'));
        System.out.println("Total:    " + String.format(Locale.ROOT, "$%,.0f", total).replace(',', '.'));
        System.out.println("==============================");
        System.out.println();

        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
    }
}