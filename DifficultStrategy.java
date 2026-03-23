public class DifficultStrategy implements MoveStrategy {

    @Override
    public int calculateMove(Player player, int roll) {

        if (roll == 6) {
            player.incrementSix();
        } else {
            player.resetSixCount();
        }

        if (player.getConsecutiveSix() == 3) {
            System.out.println(player.getName() + " rolled 3 sixes. Turn cancelled!");
            player.resetSixCount();
            return 0;
        }

        return roll;
    }

    @Override
    public boolean shouldContinueTurn(Player player, int roll) {
        return roll == 6 && player.getConsecutiveSix() < 3;
    }
}