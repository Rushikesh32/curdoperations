package com.example.curdoperations.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdoperations.entity.CurdEntity;
import com.example.curdoperations.repo.CurdRepo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CurdService {
	@Autowired CurdRepo repo;
	
	public Mono<CurdEntity> findUserById(int id){
		return repo.findById(id);
	}
	
	public Flux<CurdEntity> findAlluser(){
		return repo.findAll();
	}
	
	
	public Mono<CurdEntity> update(int id,CurdEntity user){
		return repo.findById(id).map((c)->{
			c.setName(user.getName());
			c.setAddress(user.getAddress());
			return c;
				
		}).flatMap(c->repo.save(c));
	}
	
	public Mono<CurdEntity> insert(CurdEntity user){
		return repo.save(user);
	}
	
	public Mono<Void> delete(int id){
		return repo.deleteById(id);
	}

}
