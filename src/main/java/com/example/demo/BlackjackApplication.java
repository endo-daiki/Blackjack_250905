package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.repository.UserEntityCrudRepository;

@SpringBootApplication
public class BlackjackApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlackjackApplication.class, args).getBean(BlackjackApplication.class).execute();
	}


	@Autowired
	UserEntityCrudRepository repository;
	
	private void execute() {
		//greet.greeting();
		
		executeSelect();
	}

	private void executeSelect() {
		// TODO 自動生成されたメソッド・スタブ

	}
}