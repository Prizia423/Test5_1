package com.boot.service;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.dao.ItemDAO;
import com.boot.dto.ItemDTO;

@Service
public class ItemWriteService {
	
	 @Autowired
	    private ItemDAO itemDAO;

	    public void itemWrite(ItemDTO itemDTO) {
	        HashMap<String, String> param = new HashMap<>();
	        param.put("name", itemDTO.getName());
	        param.put("price", String.valueOf(itemDTO.getPrice()));
	        param.put("description", itemDTO.getDescription());
	        
	        itemDAO.write(param);
	    }

	    public ArrayList<ItemDTO> itemList() {
	        return null; 
	    }
}
