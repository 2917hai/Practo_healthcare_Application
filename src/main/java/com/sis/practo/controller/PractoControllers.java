package com.sis.practo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class PractoControllers {

	
	@RequestMapping("/open")
	public String OpenForm(Model model)
	{
		
		return "practo";
	}
	
}
