package com.example.demo.form;

import java.io.Serializable;

import org.springframework.lang.NonNull;

import lombok.Data;
@Data
public class LoginForm implements Serializable {
	
	@NonNull
	private Integer id;
	
	@NonNull
	private String password;
}
