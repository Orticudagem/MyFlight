import java.util.ArrayList;

public class GerenciadorAeroportos {
    private ArrayList<Aeroporto> aeroportos;

    public GerenciadorAeroportos() {
        aeroportos = new ArrayList<Aeroporto>();
    }

    public void adiciona(Aeroporto a) {
        aeroportos.add(a);
    }

    public ArrayList<Aeroporto> listarTodos() {
        return new ArrayList<>(aeroportos);
    }

    public ArrayList<Aeroporto> buscaPorCodigo(String codigo) {
        ArrayList<Aeroporto> resultado = new ArrayList<Aeroporto>();
        for (Aeroporto a : aeroportos) {
            if (a.getCodigo().equalsIgnoreCase(codigo)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public ArrayList<Aeroporto> buscaPorNome(String nome) {
        ArrayList<Aeroporto> resultado = new ArrayList<Aeroporto>();
        for (Aeroporto a : aeroportos) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                resultado.add(a);
            }
        }
        return resultado;
    }
}
