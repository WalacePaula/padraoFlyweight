
public class Soldado {

    private int id;
    private int posicaoX;
    private int posicaoY;

    private Rank rank;

    public Soldado(int id, int posicaoX, int posicaoY, Rank rank) {
        this.id = id;
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
        this.rank = rank;
    }

    public void mover(int novoX, int novoY) {
        this.posicaoX = novoX;
        this.posicaoY = novoY;
        System.out.println("Soldado " + id + " (" + rank.getNome() + ") movido para (" + posicaoX + ", " + posicaoY + ")");
    }

    public String obterDetalhes() {
        return "Soldado{" +
                "id=" + id +
                ", Posição=(" + posicaoX + ", " + posicaoY + ')' +
                ", Rank='" + rank.getNome() + '\'' +
                ", Bonus Ataque=" + rank.getBonusAtaque() +
                ", Bonus Defesa=" + rank.getBonusDefesa() +
                '}';
    }
}