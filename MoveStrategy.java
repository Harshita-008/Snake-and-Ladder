public interface MoveStrategy {
    int calculateMove(Player player, int roll);
    boolean shouldContinueTurn(Player player, int roll);
}