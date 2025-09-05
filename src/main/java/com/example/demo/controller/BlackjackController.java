package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName.Form;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.GameSystem;

@Controller
@RequestMapping("blackjack")
public class BlackjackController {
	
	@Autowired
	GameSystem gameSytem;

	@GetMapping("login")
	public String loginView(Model model) {
		return "login";
	}
	
	@PostMapping("login")
	public String loginCheck(@RequestParam Integer id, @RequestParam String password) {
		gameSytem.loginCheck(id,password);
		return "redirect:mainPage";
	}
	
	@GetMapping("signup")
	public String signupView() {
		return "signup";
	}
		
	@PostMapping("signup")
	public String signupCheck() {
		return "login";
	}
	
	@RequestMapping("mainPage")
	public String mainPageView() {
		return "mainPage";
	}
	
	@RequestMapping("userInfo")
	public String userInfoView() {
		return "userInfo_home";
	}
	
	@RequestMapping("userInfo/edit")
	public String userEditView() {
		return "userInfo_edit";
	}
	
	@RequestMapping("userInfo/delete")
	public String userDeleteView() {
		return "userInfo_delete";
	}
	
	@GetMapping("ranking")
	public String rankingView(Model model) {
		model.addAttribute("rankers", gameSytem.getRanking());
		model.addAttribute("playLogs", gameSytem.getPlayInfo());
		model.addAttribute("userInfo", gameSytem.getUserInfo());
		return "ranking";
	}
	
	@GetMapping("gamePlay")
	public String gameHomeView() {
		return "blackjack_home";
	}
	
	@PostMapping("gamePlay/playerTurn")
	public String playerTurnView(Form form, Model model, @RequestParam String action) {
		model.addAttribute("players", gameSytem.gamePlay(action));
		return "blackjack_playerTurn";
	}
	
	@RequestMapping("gamePlay/result")
	public String gameResultView() {
		return "blackjack_result";
	}
}
