package com.madhu.fullstack.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.madhu.fullstack.entity.Rigisterform;
import com.madhu.fullstack.repository.Frepository;
import com.madhu.fullstack.service.Rservice;

@CrossOrigin( "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class Inventorycontroller {
	@Autowired
	private Rservice ser;
	@Autowired
	private Frepository repo;
	
	  @PostMapping("/register")
	    public ResponseEntity<Rigisterform> registerUser(@RequestBody Rigisterform register) {
	     Rigisterform rf = ser.saveData(register);
     return ResponseEntity.ok(rf);       
	  }
	  
	  @PostMapping("/login")
	    public ResponseEntity<Rigisterform> login(@RequestBody Rigisterform rf) {
//	       boolean result = ser.loginUser(rf.getName(), rf.getPassword());
//	       if(result) {
//	    	   return ResponseEntity.ok("Sucess");   
//	       }else {
//	    	   return ResponseEntity.status(401).body("Invalid");
//	       }
		  Rigisterform user =
			        ser.loginUser(rf.getName(), rf.getPassword());

			    if (user != null) {
			        return ResponseEntity.ok(user); 
			    } else {
			        return ResponseEntity.status(401).build();
			    }
	    }
	  @PatchMapping("/users/{id}")
	    public Rigisterform updateUser(@PathVariable Long id,
	            @RequestBody Rigisterform data) {
	        return ser.updateUser(id, data);
	    }
	 

}
