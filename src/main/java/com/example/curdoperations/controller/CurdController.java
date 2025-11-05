package com.example.curdoperations.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdoperations.entity.CurdEntity;
import com.example.curdoperations.service.CurdService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class CurdController {
	@Autowired	
	public CurdService curdService;
	
	@GetMapping("/CurdEntity/{id}")
	public Mono<CurdEntity> getUserById(@PathVariable int id){

		return curdService.findUserById(id);
	}
	
	@GetMapping("/findAll")
	public Flux<CurdEntity> getall(){

		return curdService.findAlluser();
	}
	
	@PutMapping("/CurdEntity/{id}")
	public Mono<CurdEntity> update(@PathVariable int id,@RequestBody CurdEntity user ){
		return curdService.update(id, user)	;	
	}
	
	@PostMapping("/insert")
	public Mono<CurdEntity> inserto(@RequestBody CurdEntity user ){

		return curdService.insert(user);
	}
	
	@DeleteMapping("/delete/{id}")
	public Mono<Void> deleteuser(@PathVariable int id){

		return curdService.delete(id);
	}
	
	
  
}

