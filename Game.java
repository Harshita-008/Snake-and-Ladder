import java.util.*;

public class Game {
    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private MoveStrategy strategy;
    private GameState state;

    public Game(Board board, List<Player> players, MoveStrategy strategy) {
        this.board = board;
        this.players = new LinkedList<>(players);
        this.strategy = strategy;
        this.dice = new Dice();
        this.state = GameState.INITIALIZED;
    }

    public void startGame() {
        state = GameState.IN_PROGRESS;

        while (state != GameState.FINISHED) {
            makeTurn();
        }
    }

    public void makeTurn() {

        Player player = players.poll();

        System.out.println("\nTurn: " + player.getName());

        boolean extraTurn;

        do {

            int roll = dice.roll();
            System.out.println(player.getName() + " rolled " + roll);

            int steps = strategy.calculateMove(player, roll);

            movePlayer(player, steps);

            if (checkWinner(player)) {
                System.out.println(player.getName() + " wins!");
                state = GameState.FINISHED;
                return;
            }

            extraTurn = strategy.shouldContinueTurn(player, roll);

        } while (extraTurn);

        players.offer(player);
    }

    public void movePlayer(Player player, int steps) {

        int newPos = player.getPosition() + steps;

        if (!board.isValidPosition(newPos)) {
            System.out.println("Move exceeds board. Stay at " + player.getPosition());
            return;
        }

        newPos = board.getJump(newPos);

        player.setPosition(newPos);

        System.out.println(player.getName() + " moved to " + newPos);
    }

    public boolean checkWinner(Player player) {
        return player.getPosition() == board.getSize();
    }
}