package com.jsp.ums;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

//rest ApI:an api which transfers the stste of an object in presrntable format 
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	UserRepository ur;
	@RequestMapping("/hi")
	public String hi() {
		System.out.println("/hi requests from client");
		return "hello from spring boot Application...";
	}


	@PostMapping("/save")
	public ResponseEntity<?> saveUser(@RequestBody User u) {
		User saveUser = ur.save(u);
		return ResponseEntity.status(201).body(saveUser);

}

	@GetMapping("/findall")
	public ResponseEntity<?> findAll(){
		List<User> find=ur.findAll();
		if(find.isEmpty()) {
			return ResponseEntity.status(404).body("not user is present.");
		}else {
			return ResponseEntity.status(200).body(find);
		}	
	}
	@GetMapping("/find/{id}")
	public ResponseEntity<?> findById(@PathVariable int id){
		Optional<User> optional=ur.findById(id);
		if(optional.isPresent()) {
			User ur=optional.get();
			return ResponseEntity.status(200).body(ur);
		}else {
			return ResponseEntity.status(404).body("invaid id,unable to find");
		}	
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable int id){
		Optional<User> optional=ur.findById(id);
		if(optional.isPresent()) {
			ur.deleteById(id);
			return ResponseEntity.status(200).body("deleted user successfully");
		}else {
			return ResponseEntity.status(400).body("invaid id,unable to find");
		}	
	}
	
	
	
	
}
