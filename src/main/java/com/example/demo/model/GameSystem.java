package com.example.demo.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PlayLogDTO;
import com.example.demo.dto.PlayerDTO;
import com.example.demo.dto.UserDTO;

@Service
public class GameSystem {
	private UserDTO uDto;
//	@Autowired
	private Blackjack bj;
//	@Autowired
	private UserAdmin uAdmin;
	@Autowired
	private Ranking ranking;
	
	public GameSystem() {

	}
	
	public void loginCheck(Integer id, String password) {
		//user情報を確認し、this.uDtoにテーブルから取得したuser情報を格納する。
		this.uDto = new UserDTO();
	}
	
	public UserDTO getUserInfo() {
		return this.uDto;
	}
	
	public PlayerDTO[] gamePlay(String action) {
		switch(action) {
			case "start":
				return this.bj.gameStart(this.uDto);
			case "hit":
				return this.bj.hit();
			case "stand":
				return this.bj.stand();
			default:
				return this.bj.gameStart(this.uDto);
		}
	}
	
	public List<UserDTO> getRanking() {
		return this.ranking.getRanking();
	}
	
	public List<PlayLogDTO> getPlayInfo(){
		return this.ranking.playInfo(this.uDto.getId());
	}
}
