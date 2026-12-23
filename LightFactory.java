public class LightFactory {
		public Switch getLight(String type) {
			if(type.equalsIgnoreCase("tubelight")) {
				return new TubeLightImpl();
			}
			
			else {
				System.out.println("not availble");
			}
			return null;
			
		}
}
