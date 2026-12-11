package parqueadero.modelo;

public class TipoVehiculo {

    private String nombre;
    private int cupos;
    private double tarifa;
    private String etiquetaReporte;

    public TipoVehiculo(String nombre, int cupos, double tarifa,
            String etiquetaReporte) {
        this.nombre = nombre;
        this.cupos = cupos;
        this.tarifa = tarifa;
        this.etiquetaReporte = etiquetaReporte;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupos() {
        return cupos;
    }

    public double getTarifa() {
        return tarifa;
    }

    public String getEtiquetaReporte() {
        return etiquetaReporte;
    }
}