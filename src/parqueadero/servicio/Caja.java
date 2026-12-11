package parqueadero.servicio;

import java.util.List;
import java.util.Locale;
import parqueadero.modelo.MedioPago;

public class Caja {

    private List<MedioPago> mediosPago;

    public Caja(List<MedioPago> mediosPago) {
        this.mediosPago = mediosPago;
    }

    private MedioPago buscarMedioPago(String nombre) {
        for (MedioPago medio : mediosPago) {
            if (medio.getNombre().equals(nombre)) {
                return medio;
            }
        }

        return null;
    }

    public double registrarPago(String medioPago, double valor) {
        MedioPago medio = buscarMedioPago(medioPago);

        if (medio == null) {
            return -1;
        }

        return medio.registrarPago(valor);
    }

    public String obtenerReferencia(String medioPago) {
        MedioPago medio = buscarMedioPago(medioPago);

        if (medio == null) {
            return "";
        }

        return medio.obtenerReferencia();
    }

    public void cerrarCaja() {
        double total = 0;

        System.out.println("======= CIERRE DE CAJA =======");

        for (MedioPago medio : mediosPago) {
            System.out.println(medio.getEtiquetaCaja()
                    + String.format(Locale.ROOT, "$%,.0f",
                            medio.getTotal()).replace(',', '.'));

            total = total + medio.getTotal();
        }

        System.out.println("Total:    "
                + String.format(Locale.ROOT, "$%,.0f", total).replace(',', '.'));

        System.out.println("==============================");
        System.out.println();

        for (MedioPago medio : mediosPago) {
            medio.reiniciarTotal();
        }
    }
}