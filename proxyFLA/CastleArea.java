package proxyFLA;

public class CastleArea implements Area {
    public void enter(Player player) {
        System.out.println("Welcome to the Castle");
    }
    public int requiredLevel() { return 20; }
    public String requiredItem() { return "Castle Key"; }
    public String getName() { return "Castle Area"; }
}
