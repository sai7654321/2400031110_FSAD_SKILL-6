package klu.Spring_Boot_MVC_Annotations;
                                                //POJO CLASS//
public class Customer {
	String name;
	String location;
	//constructor for toString	to call the object
	public Customer(String name, String location) {
		super();
		this.name = name;
		this.location = location;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	                           //toString method is used display the message to return
	@Override
	public String toString() {
		return "Customer [name=" + name + ", location=" + location + "]";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
