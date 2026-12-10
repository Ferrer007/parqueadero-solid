package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public double calcularValor(double valor) {
        return 0;
    }

    @Override
    public void pagar(double valor) {
        
    }

    @Override
    public String mostrarValor(double valor) {
        return "Mensualidad";
    }
}