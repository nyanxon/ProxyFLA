package proxyFLA;

public class AreaProxy implements Area {
	private Area RealArea;

    public AreaProxy(Area RealArea) {
        this.RealArea = RealArea;
    }

    @Override
    public void enter(Player player) {
        if (player.getLevel() < RealArea.requiredLevel()) {
            System.out.println("Access Denied: " + RealArea.getName() +
                " requires level " + RealArea.requiredLevel());
            return;
        }

        if (RealArea.requiredItem() != null &&
            !player.hasItem(RealArea.requiredItem())) {

            System.out.println("Access Denied: Missing item: " +
                RealArea.requiredItem());
            return;
        }

        RealArea.enter(player);
    }

    public int requiredLevel() { return RealArea.requiredLevel(); }
    public String requiredItem() { return RealArea.requiredItem(); }
    public String getName() { return RealArea.getName(); }
	
}
