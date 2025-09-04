package com.example.demo.dto;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.Card;

public class PlayerDTO {
	List<Card> hand;
	
	public PlayerDTO() {
		this.hand = new ArrayList<>();
	}
	
	public void draw(Card card) {
		this.hand.add(card);
	}
	
	public int getHand(){
		String pointStr = "";
		int pointVal = 0;
		for(Card card : hand) {
			pointVal += card.cardNumber.getPoint();
			pointStr += card.cardNumber.getPoint() + " ";
		}
		return pointVal;
	}
}
