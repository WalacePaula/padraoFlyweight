
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CampoDeBatalhaTest {
    @Test
    void deveRetornarDetalhesDosSoldadosCorretos() {
        CampoDeBatalha campo = new CampoDeBatalha();

        campo.adicionarSoldado(101, 1, 1, "Recruta");
        campo.adicionarSoldado(102, 2, 1, "Recruta");
        campo.adicionarSoldado(201, 5, 5, "Sargento");
        campo.adicionarSoldado(202, 6, 5, "Sargento");

        List<String> saidaEsperada = Arrays.asList(
                "Soldado{id=101, Posição=(1, 1), Rank='Recruta', Bonus Ataque=1, Bonus Defesa=1}",
                "Soldado{id=102, Posição=(2, 1), Rank='Recruta', Bonus Ataque=1, Bonus Defesa=1}",
                "Soldado{id=201, Posição=(5, 5), Rank='Sargento', Bonus Ataque=5, Bonus Defesa=4}",
                "Soldado{id=202, Posição=(6, 5), Rank='Sargento', Bonus Ataque=5, Bonus Defesa=4}"
        );

        assertEquals(saidaEsperada, campo.obterDetalhesDosSoldados());
    }

    @Test
    void deveRetornarTotalDeRanksCriadosCorreto() {
        CampoDeBatalha campo = new CampoDeBatalha();

        campo.adicionarSoldado(1001, 10, 10, "Recruta");
        campo.adicionarSoldado(1002, 11, 11, "Recruta");
        campo.adicionarSoldado(2001, 20, 20, "Cabo");
        campo.adicionarSoldado(3001, 30, 30, "Sargento");
        campo.adicionarSoldado(2002, 21, 21, "Cabo");

        assertEquals(3, RankFactory.getTotalRanksCriados());
    }

    @Test
    void deveLancarExcecaoParaRankInvalido() {
        CampoDeBatalha campo = new CampoDeBatalha();

        assertThrows(IllegalArgumentException.class, () -> {
            campo.adicionarSoldado(999, 100, 100, "General");
        });
    }

}