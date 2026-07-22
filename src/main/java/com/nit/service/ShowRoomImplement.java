package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.ShowRoom;
import com.nit.exception.ResourceNotFoundException;
import com.nit.repository.ShowRoomRepository;

@Service
public class ShowRoomImplement implements  ShowRoomService{
	@Autowired
	ShowRoomRepository srr;
	public ShowRoom add(ShowRoom show)
	{
		srr.save(show);
		ShowRoom showroom=show; 
		return showroom;
	}
	public List<ShowRoom> getAll()
	{
		List<ShowRoom> list=srr.findAll();
		return list;
	}
	public ShowRoom getOne(int id)
	{
		ShowRoom sr=srr.findById(id).orElseThrow(()->new ResourceNotFoundException("SHOWROOM ID NOT FOUND"));
		return sr;
	}
	public String update(int id,String name)
	{
		ShowRoom sr=srr.findById(id).orElseThrow(()->new ResourceNotFoundException("SHOWROOM ID NOT FOUND to update"));
		sr.setOwnerName(name);
		srr.save(sr);
		return "SHOWROOM UPDATED SUCESSFULLY";
	}
	public String delete(int id)
	{
		srr.deleteById(id);
		return "SHOWROOM DELETED SUCESSFULLY";
	}

}
