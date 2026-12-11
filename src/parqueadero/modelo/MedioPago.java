package parqueadero.modelo;

public class MedioPago {

    private String nombre;
    private String etiquetaCaja;
    private double recargo;
    private double total;
    private String prefijo;
    private int consecutivo;

    public MedioPago(String nombre, String etiquetaCaja, double recargo,
            String prefijo, int consecutivo) {
        this.nombre = nombre;
        this.etiquetaCaja = etiquetaCaja;
        this.recargo = recargo;
        this.prefijo = prefijo;
        this.consecutivo = consecutivo;
        this.total = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEtiquetaCaja() {
        return etiquetaCaja;
    }

    public double getTotal() {
        return total;
    }

    public double registrarPago(double valor) {
        valor = valor + (valor * recargo);
        total = total + valor;

        if (!prefijo.isEmpty()) {
            consecutivo++;
        }

        return valor;
    }

    public String obtenerReferencia() {
        if (prefijo.isEmpty()) {
            return "";
        }

        return prefijo + consecutivo;
    }

    public void reiniciarTotal() {
        total = 0;
    }
}