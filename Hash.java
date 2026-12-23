class Hash{
public static void main(String[] args){
	String a="BABA";
	String b="baba";
	
	Hash h=new Hash();
	Hash h1=new Hash();
	h.hashCode();
	System.out.println(h.hashCode());
		System.out.println(b.hashCode());
		
	System.out.println(a==b);
	System.out.println(h.equals(h1));
}
@Override
public int hashCode(){
	int a=122323;
	return a;
}
}