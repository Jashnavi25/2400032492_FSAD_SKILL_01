package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.entity.Hotel;
import com.klef.fsad.exam.service.HotelService;

@RestController
@RequestMapping("hotelapi")
@CrossOrigin("*")
public class HotelController 
{
	@Autowired
	private HotelService service;
	
	@GetMapping("/")
	public String home()
	{
		return "SpringBoot Rest API - JPA Hotel Entity Demo...!";
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addHotel(@RequestBody Hotel h)
	{
		return ResponseEntity.status(201).body(service.addHotel(h)); 
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateHotel(@RequestBody Hotel h)
	{
		return ResponseEntity.status(200).body(service.updateHotel(h)); 
	}
	
	@GetMapping("/displayall")
	public ResponseEntity<List<Hotel>> displayHotels()
	{
		return ResponseEntity.ok().body(service.displayHotels());
	}
}