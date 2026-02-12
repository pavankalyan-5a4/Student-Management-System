package com.pavan.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pavan.Entity.Student;
@Repository
public interface InventoryRepository extends JpaRepository<Student, Integer>{

	//Jpa will write the all logic in this layer

}
