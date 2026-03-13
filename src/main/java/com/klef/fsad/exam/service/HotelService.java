package com.klef.fsad.exam.service;

import java.util.List;

import com.klef.fsad.exam.entity.Hotel;

public interface HotelService 
{
	public String addHotel(Hotel hotel);
	public String updateHotel(Hotel hotel);
	public List<Hotel> displayHotels();
}
