package com.example.demo.model;

import com.example.demo.dto.UserDTO;
import com.example.demo.entity.User;

public class UserAdminDAO {
	private User user;
	private UserDTO uDto = new UserDTO();
	
	public UserAdminDAO(UserDTO uDto) {
		this.uDto = uDto;
	}
	
	public UserDTO getUserInfo() {
		return this.uDto;
	}
	
	public void editUserInfo(String name, String password, String checkPass) {
		//パスワードと確認用パスワードが同じかチェック
		//userを使って、DBの内容を変更
	}
}
