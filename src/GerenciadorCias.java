import java.util.ArrayList;

public class GerenciadorCias {
	private ArrayList<CiaAerea> empresas;

	public GerenciadorCias() {
		empresas = new ArrayList<>();
	}

	public void adiciona(CiaAerea cia) {
		empresas.add(cia);
	}

	public ArrayList<CiaAerea> listarTodas() {
		return new ArrayList<>(empresas);
	}

	public ArrayList<CiaAerea> buscaPorCodigo(String codigo) {
		ArrayList<CiaAerea> resultado = new ArrayList<>();
		for (CiaAerea cia : empresas) {
			if (cia.getCodigo().equalsIgnoreCase(codigo)) {
				resultado.add(cia);
			}
		}
		return resultado;
	}

	public ArrayList<CiaAerea> buscaPorNome(String nome) {
		ArrayList<CiaAerea> resultado = new ArrayList<>();
		for (CiaAerea cia : empresas) {
			if (cia.getNome().equalsIgnoreCase(nome)) {
				resultado.add(cia);
			}
		}
		return resultado;
	}
}
