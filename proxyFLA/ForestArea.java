package proxyFLA;

public class ForestArea implements Area {
    public void enter(Player player) {
        System.out.println("Welcome to the Forest");
    }
    public int requiredLevel() { return 10; }
    public String requiredItem() { return null; }
    public String getName() { return "Forest Area"; }
}