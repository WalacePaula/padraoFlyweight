import java.util.ArrayList;
import java.util.List;

public class CampoDeBatalha {

    private List<Soldado> soldados = new ArrayList<>();

    public void adicionarSoldado(int id, int posicaoX, int posicaoY, String nomeRank) {
        Rank rank = RankFactory.getRank(nomeRank);

        Soldado soldado = new Soldado(id, posicaoX, posicaoY, rank);
        soldados.add(soldado);
        System.out.println("Adicionado: " + soldado.obterDetalhes());
    }

    public void exibirStatusGeral() {
        System.out.println("\n--- Status do Campo de Batalha ---");
        for (Soldado soldado : this.soldados) {
            System.out.println(soldado.obterDetalhes());
        }
        System.out.println("Total de Soldados no campo: " + soldados.size());
        System.out.println("Total de instâncias de Rank (Flyweight) criadas: " + RankFactory.getTotalRanksCriados());
    }

    public List<String> obterDetalhesDosSoldados() {
        List<String> saida = new ArrayList<String>();
        for (Soldado soldado : this.soldados) {
            saida.add(soldado.obterDetalhes());
        }
        return saida;
    }
}