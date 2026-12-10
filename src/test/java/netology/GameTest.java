package netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class GameTest {

    @Test
    public void shouldReturnZeroWhenStrengthsAreEqual() {
        Game game = new Game();

        Player player1 = new Player(1, "Ivan", 100);
        Player player2 = new Player(2, "Petr", 100);

        game.register(player1);
        game.register(player2);

        int result = game.round("Ivan", "Petr");

        assertEquals(0, result);
    }

    @Test
    public void shouldReturnOneWhenFirstPlayerIsStronger() {
        Game game = new Game();

        Player player1 = new Player(1, "Ivan", 200);
        Player player2 = new Player(2, "Petr", 100);

        game.register(player1);
        game.register(player2);

        int result = game.round("Ivan", "Petr");

        assertEquals(1, result);
    }

    @Test
    public void shouldReturnTwoWhenSecondPlayerIsStronger() {
        Game game = new Game();

        Player player1 = new Player(1, "Ivan", 100);
        Player player2 = new Player(2, "Petr", 150);

        game.register(player1);
        game.register(player2);

        int result = game.round("Ivan", "Petr");

        assertEquals(2, result);
    }

    @Test
    public void shouldThrowExceptionWhenFirstPlayerIsNotRegistered() {
        Game game = new Game();

        Player player2 = new Player(2, "Petr", 150);
        game.register(player2);

        assertThrows(NotRegisteredException.class,
                () -> game.round("Ivan", "Petr"));
    }

    @Test
    public void shouldThrowExceptionWhenSecondPlayerIsNotRegistered() {
        Game game = new Game();

        Player player1 = new Player(1, "Ivan", 100);
        game.register(player1);

        assertThrows(NotRegisteredException.class,
                () -> game.round("Ivan", "Petr"));
    }

    @Test
    public void shouldThrowExceptionWhenBothPlayersAreNotRegistered() {
        Game game = new Game();

        assertThrows(NotRegisteredException.class,
                () -> game.round("Ivan", "Petr"));
    }
    @Test
    public void shouldReturnPlayerId() {
        Player player = new Player(1, "Ivan", 100);

        assertEquals(1, player.getId());
    }
}
