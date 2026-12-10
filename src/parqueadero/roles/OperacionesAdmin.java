package parqueadero.roles;

public interface OperacionesAdmin {

    void cerrarCaja();

    void generarReporteMensual();

    void enviarCorreoPromocional(String mensaje);
}