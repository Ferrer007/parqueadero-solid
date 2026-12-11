package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

import java.util.List;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.repositorio.Repositorio;

public class ParqueaderoService {

    private Repositorio repositorio;
    private Notificador notificador;
    private ImpresoraTiquetes impresora;
    private Caja caja;
    private ReporteMensual reporte;
    private List<TipoVehiculo> tiposVehiculo;

    public ParqueaderoService(Repositorio repositorio,
            Notificador notificador,
            ImpresoraTiquetes impresora,
            Caja caja,
            ReporteMensual reporte,
            List<TipoVehiculo> tiposVehiculo) {

        this.repositorio = repositorio;
        this.notificador = notificador;
        this.impresora = impresora;
        this.caja = caja;
        this.reporte = reporte;
        this.tiposVehiculo = tiposVehiculo;
    }

    private TipoVehiculo buscarTipoVehiculo(String nombre) {
        for (TipoVehiculo tipo : tiposVehiculo) {
            if (tipo.getNombre().equals(nombre)) {
                return tipo;
            }
        }

        return null;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

        TipoVehiculo tipo = buscarTipoVehiculo(vehiculo.getTipo());

        if (tipo == null) {
            System.out.println("Tipo de vehiculo no soportado: " + vehiculo.getTipo());
            return;
        }

        int cupos = tipo.getCupos();

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= cupos) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;

        repositorio.guardar(registro);

        impresora.imprimirEntrada(registro);
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);

        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        long minutos = Duration.between(registro.horaEntrada, hora).toMinutes();
        long horas = minutos / 60;

        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        TipoVehiculo tipo = buscarTipoVehiculo(registro.tipo);

        double valor = horas * tipo.getTarifa();

        valor = registro.cliente.calcularValor(valor);

        valor = caja.registrarPago(medioPago, valor);

        if (valor == -1) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }

        String referencia = caja.obtenerReferencia(medioPago);

        registro.cliente.pagar(valor);

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medioPago;
        registro.activo = false;

        impresora.imprimirSalida(registro, horas, referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }

        System.out.println();
    }

    public void cerrarCaja() {
        caja.cerrarCaja();
    }

    public void generarReporteMensual() {
        reporte.generar(repositorio.listar());
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }

        System.out.println();
    }
}