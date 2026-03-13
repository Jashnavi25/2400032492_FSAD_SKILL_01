package com.klef.fsad.exam.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelServiceImpl implements HotelService
{
	@Autowired
	private HotelRepository repository;
	
	@Override
	public String addHotel(Hotel hotel) 
	{
		repository.save(hotel);
		return "Hotel Added Successfully!";
	}

	@Override
	public String updateHotel(Hotel hotel) 
	{
		Optional<Hotel> optionalhotel = repository.findById(hotel.getId());
		
		if(optionalhotel.isPresent())
		{
			Hotel h = optionalhotel.get();
			
			h.setName(hotel.getName());
			h.setDate(hotel.getDate());
			h.setStatus(hotel.getStatus());
			
			repository.save(h);
			
			return "Hotel Upated Successfully!";
		}
		else
		{
			return "Hotel Id Not Found to Update!";
		}
	}

	@Override
	public List<Hotel> displayHotels() 
	{
		return repository.findAll();
	}

}