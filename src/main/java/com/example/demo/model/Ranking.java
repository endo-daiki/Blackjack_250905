package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.dto.PlayLogDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.entity.PlayLog;
import com.example.demo.entity.User;
import com.example.demo.repository.PlayLogEntityCrudRepository;
import com.example.demo.repository.UserEntityCrudRepository;

@Component
public class Ranking {
	private UserDTO user;
	
	@Autowired
	private UserEntityCrudRepository uRe; 
	@Autowired
	private PlayLogEntityCrudRepository pRe;  
	
	public Ranking() {
		
	}
	
	public Ranking(UserDTO user) {
		this.user = user;
	}
	
	public List<UserDTO> getRanking() {
		List<UserDTO> uDList = new ArrayList<>();
		List<User> uList;
		try {
			uList = uRe.getRanker();
			for(User user : uList) {
				UserDTO uD = new UserDTO(user.getId(),user.getName(),user.getTip());
				uDList.add(uD);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return uDList;
	}
	
	public List<PlayLogDTO> playInfo(Integer userId) {
		List<PlayLogDTO> pDList = new ArrayList<>();
		List<PlayLog> pList;
		try {
			pList = pRe .getPlayLog(userId);
			for(PlayLog playLog : pList) {
				PlayLogDTO pD = new PlayLogDTO(playLog.getUser_id(), playLog.getResult(), playLog.getCreated_time());
				pDList.add(pD);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pDList;
	}
}
