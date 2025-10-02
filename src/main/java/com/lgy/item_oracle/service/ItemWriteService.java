package com.lgy.item_oracle.service;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import com.lgy.item_oracle.dao.ItemDAO;


public class ItemWriteService implements ItemService {

	@Override
	public void execute(Model model) {
//		Dao에 있는 boardName , boardTitle , boardContent 값들이 필요
		Map<String, Object> map = model.asMap();
		HttpServletRequest request = (HttpServletRequest) map.get("request");
		
		String name = request.getParameter("name");
		String price = request.getParameter("price");
		String description = request.getParameter("description");
		
		ItemDAO dao = new ItemDAO();
		dao.write(name, price, description);
		
		
	}
		
		
	}

