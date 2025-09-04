package com.example.demo.dto;

import java.sql.Timestamp;

public class PlayLogDTO {
	
	private Integer id;
	private Integer userId;
	private Integer result;
	private Timestamp created_at;
	
	public PlayLogDTO() {}
	public PlayLogDTO(Integer userId, Integer result, Timestamp created_at) {
		this.userId = userId;
		this.result = result;
		this.created_at = created_at;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public Integer getUserId() {
		return userId;
	}
	public void setResult(Integer result) {
		this.result = result;
	}
	public Integer getResult() {
		return result;
	}
	public void setTime(Timestamp created_at) {
		this.created_at = created_at;
	}
	public Timestamp getTime() {
		return created_at;
	}
}
