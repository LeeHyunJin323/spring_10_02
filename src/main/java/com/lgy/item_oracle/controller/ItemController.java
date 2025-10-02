package com.lgy.item_oracle.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lgy.item_oracle.service.ItemContentService;
import com.lgy.item_oracle.service.ItemService;
import com.lgy.item_oracle.service.ItemWriteService;

import lombok.extern.slf4j.Slf4j;


@Controller
@Slf4j
public class ItemController {
      ItemService service;
      
  	//상품 목록 조회
  	@RequestMapping("/content_view")
  	public String list(Model model) {
  		log.info("@# content_view()");
  		service = new ItemContentService();
  		service.execute(model);
  		return "content_view";
  	}
//	 상품 등록
  	@RequestMapping("/write_result")
  	public String write(HttpServletRequest request, Model model) {
  		log.info("@# write_result()");
  		
  		model.addAttribute("request",request);
  		service = new ItemWriteService();
  		service.execute(model);
  		return "write_result";
  	}
  	
  	// 여기서 값을 받아서 write_result로 값을 보내주고 write_result 페이지로 리턴
  	@RequestMapping("/write_view")
  	public String write() {
  		log.info("@# write_view()");
  		return "item_write";
  		
  	}
  	
  	
}
