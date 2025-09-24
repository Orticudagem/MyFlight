import java.time.Duration;
import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {

        
        GerenciadorAeronaves gerAeronaves = new GerenciadorAeronaves();
        GerenciadorCias gerCias = new GerenciadorCias();
        GerenciadorAeroportos gerAeroportos = new GerenciadorAeroportos();
        GerenciadorRotas gerRotas = new GerenciadorRotas();
        GerenciadorVoos gerVoos = new GerenciadorVoos();

        
        CiaAerea gol = new CiaAerea("G3", "Gol Linhas Aéreas");
        CiaAerea latam = new CiaAerea("JJ", "Latam Airlines");
        gerCias.adiciona(gol);
        gerCias.adiciona(latam);

     
        Aeronave a1 = new Aeronave("B737", "Boeing 737-800");
        Aeronave a2 = new Aeronave("A320", "Airbus A320neo");
        gerAeronaves.adiciona(a1);
        gerAeronaves.adiciona(a2);

      
        Aeroporto poa = new Aeroporto("POA", "Salgado Filho", new Geo(-29.9939, -51.1711));
        Aeroporto gru = new Aeroporto("GRU", "Guarulhos", new Geo(-23.4356, -46.4731));
        Aeroporto gig = new Aeroporto("GIG", "Galeão", new Geo(-22.8090, -43.2506));
        gerAeroportos.adiciona(poa);
        gerAeroportos.adiciona(gru);
        gerAeroportos.adiciona(gig);

   
        Rota r1 = new Rota(gol, poa, gru, a1);
        Rota r2 = new Rota(latam, gru, gig, a2);
        gerRotas.adiciona(r1);
        gerRotas.adiciona(r2);

      
        Voo v1 = new Voo(r1, LocalDateTime.of(2025, 9, 23, 14, 0), Duration.ofHours(2));
        Voo v2 = new Voo(r2, LocalDateTime.of(2025, 9, 24, 10, 30), Duration.ofHours(1).plusMinutes(5));
        gerVoos.adiciona(v1);
        gerVoos.adiciona(v2);

   
        System.out.println("=== Companhias ===");
        for (CiaAerea c : gerCias.listarTodas()) {
            System.out.println(c.getCodigo() + " - " + c.getNome());
        }

        System.out.println("\n=== Aeronaves ===");
        for (Aeronave a : gerAeronaves.listarTodas()) {
            System.out.println(a.getCodigo() + " - " + a.getDescricao());
        }

        System.out.println("\n=== Aeroportos ===");
        for (Aeroporto ap : gerAeroportos.listarTodos()) {
            System.out.println(ap.getCodigo() + " - " + ap.getNome() +
                    " (" + ap.getLocal().getLatitude() + ", " + ap.getLocal().getLongitude() + ")");
        }

        System.out.println("\n=== Rotas ===");
        for (Rota r : gerRotas.listarTodas()) {
            System.out.println(r.getCia().getNome() + ": " + r.getOrigem().getCodigo() + " -> " +
                    r.getDestino().getCodigo() + " (" + r.getAeronave().getDescricao() + ")");
        }

        System.out.println("\n=== Voos ===");
        for (Voo v : gerVoos.listarTodos()) {
            System.out.println("Voo " + v.getRota().getCia().getCodigo() +
                    " | " + v.getRota().getOrigem().getCodigo() + " -> " + v.getRota().getDestino().getCodigo() +
                    " | Data/Hora: " + v.getDatahora() +
                    " | Duração: " + v.getDuracao().toHours() + "h" +
                    " | Status: " + v.getStatus());
        }
    }
}
