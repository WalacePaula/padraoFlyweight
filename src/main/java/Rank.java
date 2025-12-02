public class Rank {
    private String nome;
    private int bonusAtaque;
    private int bonusDefesa;

    public Rank(String nome, int bonusAtaque, int bonusDefesa) {
        this.nome = nome;
        this.bonusAtaque = bonusAtaque;
        this.bonusDefesa = bonusDefesa;
        System.out.println("Criando novo Rank: " + nome);
    }

    public String getNome() {
        return nome;
    }

    public int getBonusAtaque() {
        return bonusAtaque;
    }

    public int getBonusDefesa() {
        return bonusDefesa;
    }
}
