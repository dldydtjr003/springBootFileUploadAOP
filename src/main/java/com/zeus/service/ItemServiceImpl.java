package com.zeus.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.zeus.domain.Item;
import com.zeus.mapper.ItemMapper;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService {

	@Autowired
	private ItemMapper mapper;
	
	@Override
	@Transactional
	public int create(Item item) throws Exception {
		log.info("ItemServiceImpl Create입니다.");
		int count = mapper.create(item);
		return count;
	}

	@Override
	public Item read(Item i) throws Exception {
		log.info("ItemServiceImpl Read입니다.");
		Item item = mapper.read(i);
		return item;
	}

	@Override
	@Transactional
	public int update(Item item) throws Exception {
		int count = mapper.update(item);
		return count;
	}

	@Override
	@Transactional
	public int delete(Item item) throws Exception {
		int count = mapper.delete(item);
		return count;
	}

	@Override
	public List<Item> list() throws Exception {
		log.info("ItemServiceImpl List입니다.");
		List<Item> itemList = mapper.list();
		return itemList;
	}

	@Override
	public String getPicture(Item item) throws Exception {
		String url = mapper.getPicture(item);
		return url;
	}

}
