import java.util.HashMap;
import java.util.Map;

public class RankFactory {
    private static final Map<String, Rank> ranks = new HashMap<>();

    public static Rank getRank(String nome) {
        String chave = nome.toLowerCase();
        Rank rank = ranks.get(chave);

        if (rank == null) {
            switch (chave) {
                case "recruta":
                    rank = new Rank("Recruta", 1, 1);
                    break;
                case "cabo":
                    rank = new Rank("Cabo", 3, 2);
                    break;
                case "sargento":
                    rank = new Rank("Sargento", 5, 4);
                    break;
                default:
                    throw new IllegalArgumentException("Rank desconhecido: " + nome);
            }
            ranks.put(chave, rank);
        }
        return rank;
    }

    public static int getTotalRanksCriados() {
        return ranks.size();
    }
}