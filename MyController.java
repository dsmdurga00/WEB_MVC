package com.durga.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {

	//@RequestMapping(value = "/dashboard", method = RequestMethod.GET)
	
	@GetMapping("/dashboard")
	public ModelAndView dpage() {
	
		System.out.println("dpage method executed");
		
		ModelAndView mav = new ModelAndView();
		
		mav.setViewName("dboard");
		return mav;
	}
}
