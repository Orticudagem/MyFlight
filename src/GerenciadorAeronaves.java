import java.util.ArrayList;

public class GerenciadorAeronaves {
    private ArrayList<Aeronave> aeronaves;

    public GerenciadorAeronaves() {
        aeronaves = new ArrayList<>();
    }

    public void adiciona(Aeronave a) {
        aeronaves.add(a);
    }

    public ArrayList<Aeronave> listarTodas() {
        return new ArrayList<>(aeronaves);
    }

    public ArrayList<Aeronave> buscaPorCodigo(String codigo) {
        ArrayList<Aeronave> resultado = new ArrayList<>();
        for (Aeronave a : aeronaves) {
            if (a.getCodigo().equalsIgnoreCase(codigo)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public ArrayList<Aeronave> buscaPorDescricao(String descricao) {
        ArrayList<Aeronave> resultado = new ArrayList<>();
        for (Aeronave a : aeronaves) {
            if (a.getDescricao().equalsIgnoreCase(descricao)) {
                resultado.add(a);
            }
        }
        return resultado;
    }
}
