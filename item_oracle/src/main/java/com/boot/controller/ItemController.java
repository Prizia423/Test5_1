package com.boot.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.boot.dao.ItemDAO;
import com.boot.dto.ItemDTO;
import com.boot.service.ItemWriteService;

@Controller
public class ItemController {
	@Autowired
	private ItemDAO itemDAO;
	@Autowired
	private ItemWriteService writeService;

	@GetMapping("/item_write")
	public String itemWriteForm() {
		return "item_write";
	}

	@PostMapping("/write")
	public String itemWrite(@ModelAttribute ItemDTO dto, Model model) {
	    writeService.itemWrite(dto);
	    
	    model.addAttribute("item", dto);
	    return "write_result"; 
    }
	@GetMapping("/content_view")
    public String contentView(Model model) {
        ArrayList<ItemDTO> list = itemDAO.list();
        model.addAttribute("itemList", list);
        return "content_view"; 
    }
	
}
