package parqueadero.servicio;

import java.util.List;
import java.util.Locale;
import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;

public class ReporteMensual {

    private List<TipoVehiculo> tiposVehiculo;

    public ReporteMensual(List<TipoVehiculo> tiposVehiculo) {
        this.tiposVehiculo = tiposVehiculo;
    }

    public void generar(List<Registro> registros) {
        double ingresos = 0;

        System.out.println("====== REPORTE MENSUAL =======");

        for (TipoVehiculo tipo : tiposVehiculo) {
            int cantidad = 0;

            for (Registro r : registros) {
                if (r.tipo.equals(tipo.getNombre())) {
                    cantidad++;
                }
            }

            System.out.println(tipo.getEtiquetaReporte() + cantidad);
        }

        for (Registro r : registros) {
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }

        System.out.println("Ingresos:   "
                + String.format(Locale.ROOT, "$%,.0f", ingresos).replace(',', '.'));

        System.out.println("==============================");
        System.out.println();
    }
}