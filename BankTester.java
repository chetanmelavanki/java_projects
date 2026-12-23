 interface Atm {
	 void swipe();
	

}
 class HdfcBankImpl implements Atm{

	@Override
	 public void swipe() {
		System.out.println("HDFC bank card is swiped");
	}

}
 class BankFactory {
	
	  Atm getBank(String type) {
		if(type.equalsIgnoreCase("hdfcbank")) {
			return new HdfcBankImpl();
		}else {
			System.out.println("invalind atm card");
		}
		return null;
		}
	}
	
 class BankTester {
	public static void main(String[] args) {
	
		Atm bank=new BankFactory().getBank("HDFCBANK");
		if(bank!=null){
			bank.swipe();
		}
		Atm bank1=new HdfcBankImpl();
		bank1.swipe();

	}
}