package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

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

    public ParqueaderoService(Repositorio repositorio,
            Notificador notificador,
            ImpresoraTiquetes impresora,
            Caja caja,
            ReporteMensual reporte) {

        this.repositorio = repositorio;
        this.notificador = notificador;
        this.impresora = impresora;
        this.caja = caja;
        this.reporte = reporte;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

        int cupos;

        switch (vehiculo.getTipo()) {
            case "CARRO":
                cupos = 2;
                break;
            case "MOTO":
                cupos = 3;
                break;
            case "BICICLETA":
                cupos = 5;
                break;
            default:
                System.out.println("Tipo de vehiculo no soportado: " + vehiculo.getTipo());
                return;
        }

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

        double valor;

        if (registro.tipo.equals("CARRO")) {
            valor = horas * 4000;
        } else if (registro.tipo.equals("MOTO")) {
            valor = horas * 2000;
        } else if (registro.tipo.equals("BICICLETA")) {
            valor = horas * 500;
        } else {
            valor = 0;
        }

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