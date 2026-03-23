public class EasyStrategy implements MoveStrategy {

    @Override
    public int calculateMove(Player player, int roll) {
        if (roll == 6) {
            player.incrementSix();
        } else {
            player.resetSixCount();
        }
        return roll;
    }

    @Override
    public boolean shouldContinueTurn(Player player, int roll) {
        return roll == 6;
    }
}