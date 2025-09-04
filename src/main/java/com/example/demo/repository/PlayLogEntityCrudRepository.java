package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.entity.PlayLog;

public interface PlayLogEntityCrudRepository extends CrudRepository<PlayLog, Integer> {

	@Query("select * from public.playlog where user_id = :id")
	List<PlayLog> getPlayLog(Integer id);
	
}
