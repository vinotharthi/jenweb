package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Webclient {
	@GetMapping(value="webget")
	public String webget() {
		return "web development";
	}

}
