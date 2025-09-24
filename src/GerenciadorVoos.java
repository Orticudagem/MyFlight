import java.util.ArrayList;
import java.time.LocalDateTime;

public class GerenciadorVoos {
    private ArrayList<Voo> voos;

    public GerenciadorVoos() {
        voos = new ArrayList<Voo>();
    }

    public void adiciona(Voo v) {
        voos.add(v);
    }

    public ArrayList<Voo> listarTodos() {
        return new ArrayList<Voo>(voos);
    }

    public ArrayList<Voo> buscaPorCia(String codigoCia) {
        ArrayList<Voo> resultado = new ArrayList<Voo>();
        for (Voo v : voos) {
            if (v.getRota().getCia().getCodigo().equalsIgnoreCase(codigoCia)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public ArrayList<Voo> buscaPorOrigem(String codigoAeroporto) {
        ArrayList<Voo> resultado = new ArrayList<Voo>();
        for (Voo v : voos) {
            if (v.getRota().getOrigem().getCodigo().equalsIgnoreCase(codigoAeroporto)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public ArrayList<Voo> buscaPorDestino(String codigoAeroporto) {
        ArrayList<Voo> resultado = new ArrayList<>();
        for (Voo v : voos) {
            if (v.getRota().getDestino().getCodigo().equalsIgnoreCase(codigoAeroporto)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public ArrayList<Voo> buscaPorData(LocalDateTime data) {
        ArrayList<Voo> resultado = new ArrayList<Voo>();
        for (Voo v : voos) {
            if (v.getDatahora().equals(data)) {
                resultado.add(v);
            }
        }
        return resultado;
    }
}
