package parqueadero.modelo;

public class Vehiculo {

    protected String identificador;
    protected String tipo;

    public Vehiculo(String identificador, String tipo) {
        this.identificador = identificador;
        this.tipo = tipo;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getTipo() {
        return tipo;
    }
}