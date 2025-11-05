package com.example.curdoperations.repo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.example.curdoperations.entity.CurdEntity;

public interface CurdRepo extends ReactiveMongoRepository<CurdEntity, Integer> {
	

}