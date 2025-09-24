import java.util.ArrayList;

public class GerenciadorRotas {
    private ArrayList<Rota> rotas;

    public GerenciadorRotas() {
        rotas = new ArrayList<Rota>();
    }

    public void adiciona(Rota r) {
        rotas.add(r);
    }

    public ArrayList<Rota> listarTodas() {
        return new ArrayList<Rota>(rotas);
    }

    public ArrayList<Rota> buscaPorCia(String codigoCia) {
        ArrayList<Rota> resultado = new ArrayList<>();
        for (Rota r : rotas) {
            if (r.getCia().getCodigo().equalsIgnoreCase(codigoCia)) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    public ArrayList<Rota> buscaPorOrigem(String codigoAeroporto) {
        ArrayList<Rota> resultado = new ArrayList<>();
        for (Rota r : rotas) {
            if (r.getOrigem().getCodigo().equalsIgnoreCase(codigoAeroporto)) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    public ArrayList<Rota> buscaPorDestino(String codigoAeroporto) {
        ArrayList<Rota> resultado = new ArrayList<Rota>();
        for (Rota r : rotas) {
            if (r.getDestino().getCodigo().equalsIgnoreCase(codigoAeroporto)) {
                resultado.add(r);
            }
        }
        return resultado;
    }
}
