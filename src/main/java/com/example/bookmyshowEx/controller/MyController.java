package com.example.bookmyshowEx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/bookmyshow")
public class MyController {
	
	@RequestMapping(value = "/location", method = RequestMethod.GET)
	public String location() 
	{
		return "search for your city";
		//return "auto detect my location";
	}
	
	@GetMapping("/homepage")
	public String home()
	{
		return "recommended movies";
	}
		
	@GetMapping("/movies")
	public String movies() 
	{
		return "now showing / explore upcoming movies";
	}
	
	@GetMapping("/liveEvents")
	public String liveEvents()
	{
		return"commedy shows/ music shows/ sports";
	}
	
	@PutMapping("/profile")
	public String profile()
	{
		return"hii edit your profile";
	}
	
}

