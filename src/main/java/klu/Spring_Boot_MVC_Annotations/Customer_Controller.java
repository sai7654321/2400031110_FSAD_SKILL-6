package klu.Spring_Boot_MVC_Annotations;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Customer_Controller {
	
	@GetMapping("/customer")
	//many customers are used to map
	public Customer displaycustomer() {
		Customer c=new Customer("sai","annavaram");
		return c;
		
		
	}
	
	

}
