package com.boot.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.dao.ItemDAO;
import com.boot.dto.ItemDTO;

@Service
public class ItemContentService {
	
	 @Autowired
	    private ItemDAO itemDAO;

	    public void itemWrite(ItemDTO itemDTO) {
	    }

	    public ArrayList<ItemDTO> itemList() {
	        return itemDAO.list();
	    }
}
