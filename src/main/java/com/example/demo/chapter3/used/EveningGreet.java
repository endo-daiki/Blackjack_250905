package com.example.demo.chapter3.used;

import org.springframework.stereotype.Component;

@Component
public class EveningGreet implements Greet {

	@Override
	public void greeting() {
		// TODO 自動生成されたメソッド・スタブ
		System.out.println("Good Evening");
	}

}
