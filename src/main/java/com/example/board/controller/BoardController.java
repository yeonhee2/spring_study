package com.example.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BoardController {

	@GetMapping("/")
	public String index() {
		return "index"; // .html쓰면 안됨, 파일명만 쓰기!!!!!
	}
}
