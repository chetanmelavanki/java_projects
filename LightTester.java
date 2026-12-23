public class LightTester {
	public static void main(String[] args) {
		Switch on=new LightFactory().getLight("tubelight");
		if(on !=null) {
			on.sOn();
			on.sOff();
		}
		
	}

}
