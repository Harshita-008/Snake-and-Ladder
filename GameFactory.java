import java.util.*;

public class GameFactory {
    
    public static Game createGame(int n, int playersCount, String level) {
        Board board = new Board(n);

        Random rand = new Random();
        int limit = n * n;

        Set<Integer> occupied = new HashSet<>();

        // create snakes
        for (int i = 0; i < n; i++) {

            int head;
            int tail;

            int attempts = 0;
            int maxAttempts = 1000;

            do {
                head = rand.nextInt(limit - 2) + 2; // ensures head < limit
                tail = rand.nextInt(head - 1) + 1;
                attempts++;
            } while (
                (occupied.contains(head) ||
                 occupied.contains(tail) ||
                 board.createsCycle(head, tail))
                && attempts < maxAttempts
            );

            if (attempts == maxAttempts) {
                throw new RuntimeException("Unable to place snakes without conflict");
            }

            occupied.add(head);
            occupied.add(tail);

            board.addEntity(new Snake(head, tail));
        }

        // create ladders
        for (int i = 0; i < n; i++) {

            int start;
            int end;

            int attempts = 0;
            int maxAttempts = 1000;

            do {
                start = rand.nextInt(limit - 1) + 1;
                end = rand.nextInt(limit - start) + start + 1;
                attempts++;
            } while (
                (occupied.contains(start) ||
                 occupied.contains(end) ||
                 board.createsCycle(start, end))
                && attempts < maxAttempts
            );

            if (attempts == maxAttempts) {
                throw new RuntimeException("Unable to place ladders without conflict");
            }

            occupied.add(start);
            occupied.add(end);

            board.addEntity(new Ladder(start, end));
        }

        List<Player> players = new ArrayList<>();

        for (int i = 1; i <= playersCount; i++) {
            players.add(new Player("P" + i, "Player-" + i));
        }

        MoveStrategy strategy;

        if (level.equalsIgnoreCase("easy"))
            strategy = new EasyStrategy();
        else
            strategy = new DifficultStrategy();

        return new Game(board, players, strategy);
    }
}