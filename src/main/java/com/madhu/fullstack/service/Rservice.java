package com.madhu.fullstack.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.madhu.fullstack.entity.Rigisterform;
import com.madhu.fullstack.repository.Frepository;

@Service
public class Rservice  implements Iservice{
	@Autowired
	private Frepository repo;
	
	public Rigisterform saveData(Rigisterform reg) {
		Rigisterform data = repo.save(reg);
		return data;
		
	}
	
	public Rigisterform loginUser(String name, String password) {
	
//		Optional<Rigisterform> rf = repo.findByNameAndPassword(name, password);
//	         return  rf.isPresent() ;
		return repo.findByNameAndPassword(name, password).orElse(null);
	}
	
    
	public Rigisterform updateUser(Long id, Rigisterform data) {
	
		 Rigisterform user = repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        user.setName(data.getName());
	        user.setAge(data.getAge());
	        user.setEmail(data.getEmail());
	        user.setContact(data.getContact());
	        user.setAddress(data.getAddress());

	        return repo.save(user);
	}
	
	

}
