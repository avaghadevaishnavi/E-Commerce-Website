package com.example.hello.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Section;
import com.example.hello.exception.OrderItemNotFoundException;
import com.example.hello.exception.SectionNotFoundException;
import com.example.hello.repository.Sectionrepository;
import com.example.hello.service.SectionService;
@Service
public class SectionDao implements SectionService{
	
	@Autowired
	private Sectionrepository repository;

	@Override
	public Section saveseaction(Section section) {
		return repository.save(section);
	}

	@Override
	public Section getsectionById(int s_id) {
		return repository.findById(s_id).orElseThrow(()->new SectionNotFoundException("customer not found"+s_id));
	}

	@Override
	public Section updatesection(int s_id, Section section) {
		Section existing =repository.findById(s_id).orElse(null);
		if(existing!=null) {
			existing.setS_name(section.getS_name());
			existing.setAboutsection(section.getAboutsection());
			existing.setItems(section.getItems());
			return repository.save(existing);
		}
		return null;
	}

	@Override
	public void deletesection(int s_id) {
        repository.deleteById(s_id);		
	}

	@Override
	public List<Section> getallsection() {
		// TODO Auto-generated method stub
		return  repository.findAll();
	}

}
