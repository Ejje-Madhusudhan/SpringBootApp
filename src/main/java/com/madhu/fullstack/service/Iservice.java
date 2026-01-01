package com.madhu.fullstack.service;

import com.madhu.fullstack.entity.Rigisterform;

public interface Iservice {
	
//	 Rigisterform login(Rigisterform rf) ;
	 Rigisterform loginUser(String name, String password);
	 Rigisterform updateUser(Long id, Rigisterform data);
		 
		
	 

}
