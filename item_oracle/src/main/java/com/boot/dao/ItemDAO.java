package com.boot.dao;

import java.util.ArrayList;
import java.util.HashMap;

import com.boot.dto.ItemDTO;


public interface ItemDAO {

	public ArrayList<ItemDTO> list();
	public void write(HashMap<String, String> param);
}


