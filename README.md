# Snake and Ladder
A comprehensive implementation of the classic Snake and Ladder game following SOLID principles and design patterns.

# Features
- Snake-and-ladder game played on an `n x n` board.
- Random placement of snakes and ladders while avoiding conflicting start/end positions and preventing cycles in the jump graph.
- Multi-player turn system using a queue (`P1, P2, ...`) with round-robin turns.
- Dice-based movement (`1..6`) each time a player takes a turn.
- Win condition: a player wins when their position reaches the final board square (`n*n`).
- Difficulty modes controlled via a pluggable `MoveStrategy`:
  - `easy`: rolling a `6` grants an extra turn.
  - `difficult`: rolling a `6` grants extra turns up to 3 consecutive `6`s; on the 3rd consecutive `6`, the turn is cancelled and the six-counter resets.

# Design Patterns
- Strategy Pattern: `MoveStrategy` interface with `EasyStrategy` and `DifficultStrategy` implementations.
- Factory Pattern: `GameFactory.createGame(...)` builds the full `Game` object (board entities, players, and strategy).
- Dependency Injection (by constructor): `Game` receives `Board`, `List<Player>`, and `MoveStrategy` rather than instantiating them internally.
- Inheritance for board entities: `BoardEntity` (abstract) is extended by `Snake` and `Ladder`.

# System Concepts
- Board model
  - The board size is computed as `size = n * n`.
  - Entities (snakes/ladders) are stored in a `Map<Integer, BoardEntity>` keyed by their `start` position.
  - When a player lands on a position with an entity, the game calls `Board.getJump(pos)` to move them to the entity's `end`.
  - `Board.isValidPosition(pos)` prevents moves that exceed `n*n`.
- Jump graph constraint (cycle prevention)
  - `Board.createsCycle(start, end)` checks whether adding a new snake/ladder edge would introduce a cycle in the jump mapping.
  - `GameFactory` uses this to ensure random placements remain consistent.
- Game flow and state
  - `GameState` controls the lifecycle: `INITIALIZED -> IN_PROGRESS -> FINISHED`.
  - The main loop runs `makeTurn()` until a winner is detected.
- Turn rules
  - `Game.makeTurn()` dequeues the next `Player`, then repeatedly:
    - Rolls dice via `Dice.roll()`.
    - Computes movement steps via `strategy.calculateMove(player, roll)`.
    - Moves the player using `movePlayer(player, steps)`.
    - Checks win condition.
    - Decides whether the player gets another roll using `strategy.shouldContinueTurn(player, roll)`.
  - After the turn ends, the player is re-enqueued.
- Difficulty tracking (consecutive sixes)
  - `Player` maintains `consecutiveSix` and helper methods to increment/reset it.
  - Strategies update `consecutiveSix` to enforce difficulty-specific rules.

# Class Diagram

![alt text](<Snake and Ladder.png>)

# Usage
- Start the program and enter:
  - `n`: board size multiplier (creates an `n x n` board)
  - `players`: number of players
  - `difficulty`: `easy` or `difficult`
- Watch the console output:
  - Each player turn begins with `Turn: <playerName>`.
  - Each roll prints `<playerName> rolled <roll>`.
  - Each move prints `<playerName> moved to <newPos>` (or a message when a move exceeds the board).
  - When using `difficult`, on the 3rd consecutive `6` the program prints:
    - `<playerName> rolled 3 sixes. Turn cancelled!`
  - The game ends when a player prints:
    - `<playerName> wins!`

# Running
1. Compile (from the folder containing the `.java` files):
   ```powershell
   javac *.java
   ```
2. Run:
   ```powershell
   java Main
   ```
3. Provide input when prompted:
   - `Enter n (board size n x n):`
   - `Enter number of players:`
   - `Enter difficulty (easy/difficult):`

# Example Output
Note: Snakes/ladders and dice rolls are random, so your exact output will vary.
```text
Enter n (board size n x n): 3
Enter number of players: 2
Enter difficulty (easy/difficult): easy

Turn: Player-1
Player-1 rolled 4
Player-1 moved to 4

Turn: Player-2
Player-2 rolled 6
Player-2 moved to 6
Player-2 rolled 6
Player-2 moved to 9
Player-2 wins!
```

# Key Design Principles
- Separation of concerns: `Game` handles the turn loop; `Board` handles jump logic and validity; `Dice` handles randomness; strategies encapsulate difficulty rules.
- Open/Closed Principle: new difficulty behaviors can be added by implementing `MoveStrategy` without changing `Game`.
- Composition over inheritance: `Game` is composed with a `MoveStrategy` and `Board`.
- Encapsulation: board entities and player state are stored behind their respective classes (`BoardEntity`, `Player`).
- Robust random generation: snake/ladder placement retries and cycle checks (`createsCycle`) prevent invalid board states.
