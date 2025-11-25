package proxyFLA;

import java.util.List;

public class Player {
    private int level;
    private List<String> items;

    public Player(int level, List<String> items) {
        this.level = level;
        this.items = items;
    }

    public int getLevel() { return level; }
    public boolean hasItem(String item) { return items.contains(item); }
}

