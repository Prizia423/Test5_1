package com.boot.service;

import java.util.ArrayList;

import com.boot.dto.ItemDTO;

public interface ItemService {
	public void itemWrite(ItemDTO itemDTO);
	public ArrayList<ItemDTO> itemList();
}
