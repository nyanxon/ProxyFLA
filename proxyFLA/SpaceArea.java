package proxyFLA;

public class SpaceArea implements Area {
    public void enter(Player player) {
        System.out.println("Welcome to the Space");
    }
    public int requiredLevel() { return 50; }
    public String requiredItem() { return "Space Suit"; }
    public String getName() { return "Space Area"; }
}
