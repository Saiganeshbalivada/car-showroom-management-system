package com.nit.service;

import java.util.List;

import com.nit.entity.ShowRoom;

public interface ShowRoomService {
ShowRoom add(ShowRoom show);
List<ShowRoom> getAll();
ShowRoom getOne(int id);
String update(int id,String name);
String delete(int id);
}
