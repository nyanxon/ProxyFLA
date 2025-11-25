package proxyFLA;

import java.util.List;

public class Main {

	 public static void main(String[] args) {
		 Player player = new Player(30, List.of("Castle Key"));

		 Area Forest = new AreaProxy(new ForestArea());
	     Area Castle = new AreaProxy(new CastleArea());
	     Area Space = new AreaProxy(new SpaceArea());

	     Forest.enter(player);    
	     Castle.enter(player);     
	     Space.enter(player);
	        
	 }
}
