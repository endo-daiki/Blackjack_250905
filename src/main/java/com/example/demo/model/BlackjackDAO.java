package com.example.demo.model;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DealerDTO;
import com.example.demo.dto.PlayerDTO;
import com.example.demo.dto.UserDTO;

@Service
public class BlackjackDAO {
	
	private UserDTO uDto;
	private Deck deck;
	private PlayerDTO player;
	private DealerDTO dealer;
	
	public BlackjackDAO() {
		
	}
	
	public PlayerDTO[] gameStart(UserDTO uDto) {
		this.uDto = uDto;
		this.deck = new Deck();
		this.player = new PlayerDTO();
		this.dealer = new DealerDTO();
		this.player.draw(this.deck.pull());
		this.player.draw(this.deck.pull());
		this.dealer.draw(this.deck.pull());
		this.dealer.draw(this.deck.pull());
		PlayerDTO[] l = new PlayerDTO[2];
		l[0] = this.player;
		l[1] = this.dealer;
		return l;
	}
	
	public PlayerDTO[] hit() {
		PlayerDTO[] l = new PlayerDTO[2];
		this.player.draw(this.deck.pull());
		if(player.getHand() > 21) {
			this.stand();
		} else {
			l[0] = this.player;
			l[1] = this.dealer;
		}
		return l;			
	}
	
	public PlayerDTO[] stand() {
		//this.dealer.draw(this.deck.pull());
		PlayerDTO[] l = new PlayerDTO[2];
		l[0] = this.player;
		l[1] = this.dealer;
		return l;
	}
	
//	public PlayerDTO[] gameStop() {
//		this.uDto = uDto;
//		this.deck = new Deck();
//		this.player = new PlayerDTO();
//		this.dealer = new PlayerDTO();
//		this.player.draw(this.deck.pull());
//		this.player.draw(this.deck.pull());
//		this.dealer.draw(this.deck.pull());
//		this.dealer.draw(this.deck.pull());
//		PlayerDTO[] l = new PlayerDTO[2];
//		l[0] = this.player;
//		l[1] = this.dealer;
//		return l;
//	}
}
