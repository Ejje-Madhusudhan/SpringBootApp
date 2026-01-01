package com.madhu.fullstack.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.madhu.fullstack.entity.Rigisterform;

@Repository
public interface Frepository  extends JpaRepository<Rigisterform, Long>{

	 Optional<Rigisterform> findByNameAndPassword(
	            String name,
	            String password
	    );

}
