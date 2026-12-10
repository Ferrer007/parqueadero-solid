package parqueadero.repositorio;

import java.util.ArrayList;
import java.util.List;

import parqueadero.modelo.Registro;

public class RepositorioMemoria implements Repositorio {

    private List<Registro> registros = new ArrayList<>();

    @Override
    public void guardar(Registro registro) {
        registros.add(registro);
    }

    @Override
    public Registro buscarActivo(String identificador) {
        for (Registro r : registros) {
            if (r.identificador.equals(identificador) && r.activo) {
                return r;
            }
        }
        return null;
    }

    @Override
    public int contarActivosPorTipo(String tipo) {
        int cantidad = 0;
        for (Registro r : registros) {
            if (r.tipo.equals(tipo) && r.activo) {
                cantidad++;
            }
        }
        return cantidad;
    }

    @Override
    public List<Registro> listar() {
        return registros;
    }
}