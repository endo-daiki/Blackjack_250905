package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.entity.User;

public interface UserEntityCrudRepository extends CrudRepository<User, Integer> {

	@Query("select id, name, tip from public.user order by tip desc limit 5")
	List<User> getRanker();
	
}
