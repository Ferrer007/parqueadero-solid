package parqueadero.modelo;

import java.util.Locale;

public class Cliente {

    protected String nombre;
    protected String correo;
    protected boolean estudiante;
    protected double totalPagado;

    public Cliente(String nombre, String correo, boolean estudiante) {
        this.nombre = nombre;
        this.correo = correo;
        this.estudiante = estudiante;
    }

    public double calcularValor(double valor) {
        if (estudiante) {
            valor = valor - (valor * 0.10);
        }
        return valor;
    }

    public void pagar(double valor) {
        totalPagado = totalPagado + valor;
    }

    public String mostrarValor(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isEstudiante() {
        return estudiante;
    }

    public double getTotalPagado() {
        return totalPagado;
    }
}