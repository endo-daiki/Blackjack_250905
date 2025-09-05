package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.example.demo.dto.PlayLogDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.model.RankingDAO;

@ExtendWith(SpringExtension.class)
@SpringBootTest
class RankingTest {

	@Autowired
	RankingDAO ranking;
	
	@Test
	void testGetRanking() {
		List<UserDTO> testList = ranking.getRanking();
		assertEquals("test10", testList.get(0).getName());
	}
	
	@Test
	void testPlayInfo() {
		List<PlayLogDTO> testList = ranking.playInfo(1);
		assertEquals(11, testList.size());
		
	}

}
