package klu.Spring_Boot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ResponseBody;

@Controller
//@ResponseBody->it print the return value:
public class User_html {
	@GetMapping("/html")
	public String gethtml() {   //method
		return"index";
	}

}
