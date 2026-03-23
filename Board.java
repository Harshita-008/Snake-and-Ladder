import java.util.*;

public class Board {
    private int size;
    private Map<Integer, BoardEntity> entities;

    public Board(int n) {
        this.size = n * n;
        this.entities = new HashMap<>();
    }

    public int getSize() {
        return size;
    }

    public void addEntity(BoardEntity entity) {
        entities.put(entity.getStart(), entity);
    }

    public int getJump(int pos) {
        if (entities.containsKey(pos)) {
            BoardEntity e = entities.get(pos);
            return e.getEnd();
        }
        return pos;
    }

    public boolean isValidPosition(int pos) {
        return pos <= size;
    }

    public Map<Integer, BoardEntity> getEntities() {
        return entities;
    }

    // Detect cycle of snake and ladder
    public boolean createsCycle(int start, int end) {
        Map<Integer, Integer> graph = new HashMap<>();

        for (BoardEntity e : entities.values()) {
            graph.put(e.getStart(), e.getEnd());
        }

        graph.put(start, end);

        Set<Integer> visited = new HashSet<>();
        int curr = start;

        while (graph.containsKey(curr)) {
            if (visited.contains(curr)) return true;
            visited.add(curr);
            curr = graph.get(curr);
        }

        return false;
    }
}