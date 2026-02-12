package com.pavan.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pavan.Entity.Student;
import com.pavan.Repository.InventoryRepository;

@Service
public class InventoryService {

	@Autowired
	private InventoryRepository repository;
	
	//method to insert the data
	public Student insert(Student s) {
		Student s1= repository.save(s);
		return s1;
	}
	
	//method read all the data
	public List<Student> readAll(){
		List<Student> all=repository.findAll();
		return all;
	}
	
	//method update the data
	public Student update(int id,Student np) {
		Optional<Student> temp= repository.findById(id);
		if(temp.isPresent()) {
			Student s1= temp.get();
			s1.setName(np.getName());
			s1.setEmail(np.getEmail());
			s1.setPhno(np.getPhno());
			return repository.save(s1);
		}else {
			throw new RuntimeException("there no data with this "+id); 
		}
	}
	//method delete the record by id
	public void delete(int id) {
		repository.deleteById(id);
	}
}
