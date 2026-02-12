package com.pavan.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pavan.Entity.Student;
import com.pavan.Service.InventoryService;

@RestController
@RequestMapping("/student")
public class InventoryController {

	@Autowired
	private InventoryService service;
	
	//1.web service to insert | save the data
	@PostMapping("/insert")
	public ResponseEntity<Student> insert(@RequestBody Student s){
		Student s1=service.insert(s);
		return ResponseEntity.ok(s1);
	}
	//2.web service to read all the data
	@GetMapping("/readall")
	public List<Student> readAll(){
		List<Student> all = service.readAll();
		return all;
	}
	//3.web service to update the data by rollno
	@PutMapping("/update/{rollno}")
	public Student update(@PathVariable int rollno ,@RequestBody Student s) {
		Student s1= service.update(rollno, s);
		return s1;
	}
	//4.web service delete the record by roll no
	@DeleteMapping("/delete/{rollno}")
	public void delete(@PathVariable int rollno) {
		 service.delete(rollno);
	}
}
