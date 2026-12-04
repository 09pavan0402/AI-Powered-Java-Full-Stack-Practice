package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UserController {
	@RequestMapping("/hii")
//	@ResponseBody
	public String sayHii(Model model) {
		model.addAttribute("name", "denesh");
		return "Hii";
	}
	@RequestMapping("/bye")
	@ResponseBody
	public String sayBye() {
		return "Bye Guys";
	}
}
