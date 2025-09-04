package com.example.demo.dto;

public class UserDTO {
	
	private Integer id;
	private String name;
	private String password;
	private Integer playing;
	private Integer tip;
	
	public UserDTO() {
		this.id = 1;
		this.name = "daiki";
		this.password = "password";
		this.playing = 0;
		this.tip = 100;
	}
	
	public UserDTO(Integer id, String name, Integer tip) {
		this.id = id;
		this.name = name;
		this.tip = tip;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public Integer getId() {
		return this.id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getPassword() {
		return this.password;
	}
	
	public void setPlaying(Integer playing) {
		this.playing = playing;
	}
	
	public Integer getPlaying() {
		return this.playing;
	}
	
	public void setTip(Integer tip) {
		this.tip = tip;
	}
	
	public Integer getTip() {
		return this.tip;
	}
}
