package parqueadero.servicio;

import java.util.List;
import java.util.Locale;
import parqueadero.modelo.Registro;

public class ReporteMensual {

    public void generar(List<Registro> registros) {
        int carros = 0;
        int motos = 0;
        int bicicletas = 0;
        double ingresos = 0;

        for (Registro r : registros) {
            if (r.tipo.equals("CARRO")) {
                carros++;
            } else if (r.tipo.equals("MOTO")) {
                motos++;
            } else if (r.tipo.equals("BICICLETA")) {
                bicicletas++;
            }

            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }

        System.out.println("====== REPORTE MENSUAL =======");
        System.out.println("Carros:     " + carros);
        System.out.println("Motos:      " + motos);
        System.out.println("Bicicletas: " + bicicletas);
        System.out.println("Ingresos:   " + String.format(Locale.ROOT, "$%,.0f", ingresos).replace(',', '.'));
        System.out.println("==============================");
        System.out.println();
    }
}