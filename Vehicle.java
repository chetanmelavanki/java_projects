 public class Vehicle {
private String name;

private int price;
int id;
 public String getName(){

 return name;
 }

 public void setName(String name){
	this.name=name;
 }
 
 
 @Override
 
 public  int  hashCode(){
	
		 
	 return  this.id;
 }
@Override
public boolean equals(Object obj){
Vehicle vhcl = (Vehicle) obj;
	if(this.id==vhcl.id){
	return true;
	}

	return false;
}


}