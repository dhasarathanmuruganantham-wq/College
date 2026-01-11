package com.College.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.College.Entity.CollegeEntity;
import com.College.service.CollegeService;

@RestController
@RequestMapping(value="/emp/api")
public class CollegeController {
      @Autowired
      CollegeService as;
      
 @PostMapping(value="/postAll")
 public String PostAll(@RequestBody List<CollegeEntity> a) {
	 return as.PostAll(a);
 }
 @GetMapping(value="/getAll")
 public List<CollegeEntity> getAll()
 {
	 return as.getAll();
 }
 @PatchMapping(value="/updateById/{a}")
 public String updateById(@RequestBody CollegeEntity e,@PathVariable Integer a)
 {
	 return as.updateById(e,a);
	 
 }
 @PutMapping(value="/updateById/{a}")
 public String updateByid(@RequestBody CollegeEntity e,@PathVariable Integer a)
 {
   return as.updateByid(e,a); 
}
 @DeleteMapping(value="/deleteByid/{a}")
 public String deletebyid(Integer a) 
 {
  return as.deletebyid(a);	 
 }
 @DeleteMapping(value="/DeleteAll")
 public String DeleteAll()
 {
	 return as.DeleteAll();
 }
 
}