package com.example.demo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.example.demo.util.CardNumber;
import com.example.demo.util.Suit;

public class Deck {
	private List<Card> deck;
	private final Suit[] suit = Suit.values();
	private final CardNumber[] cardNumber = CardNumber.values();

	public Deck() {
		deck = new ArrayList<Card>();

		for(Suit suit : suit) {
			for(CardNumber no : cardNumber) {
				Card card = new Card(suit, no);
				deck.add(card);
			}
		}
		
		Collections.shuffle(deck);
	}

	public Card pull() {
		Card card = deck.get(0);
		deck.remove(0);

		return card;
	}
}
