package com.kodnest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/greeting")
public class Spring {
	
	@GetMapping("/greet")
	@ResponseBody
	public String display() {
		return "Hello This is from SpringBoot";
	}

}
