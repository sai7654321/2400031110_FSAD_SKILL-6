package klu.Spring_Boot_MVC_Annotations;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@RestController=@Controller+@Responsebody
@RestController
@RequestMapping("Restcontroller")
public class User_RestController {
	@GetMapping("d7")
	public String display7() {
		return "rest controller from display7 mathod";
	}
	@GetMapping("d8")
	public String display8() {
		
		return " rest controller from display8 method";
	}
	

}
