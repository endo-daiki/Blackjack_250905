package com.example.demo.entity;

import java.sql.Timestamp;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayLog {

	@Id
	private Integer id;
	private Integer user_id;
	private Integer result;
	private Timestamp created_time;
}
