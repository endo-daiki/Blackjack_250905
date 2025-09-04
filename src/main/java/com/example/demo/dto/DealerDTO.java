package com.example.demo.dto;

public class DealerDTO extends PlayerDTO {

	public int getHand() {
		return hand.get(0).cardNumber.getPoint();
	}
}
