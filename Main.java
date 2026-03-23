import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n (board size n x n): ");
        int n = sc.nextInt();

        System.out.print("Enter number of players: ");
        int players = sc.nextInt();

        System.out.print("Enter difficulty (easy/difficult): ");
        String level = sc.next();

        Game game = GameFactory.createGame(n, players, level);

        game.startGame();
    }
}