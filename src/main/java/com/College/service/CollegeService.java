package com.College.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.College.Dao.CollegeDao;
import com.College.Entity.CollegeEntity;

@Service
public class CollegeService {
    @Autowired
    CollegeDao de;
 public String PostAll(List<CollegeEntity> a)
 {
	 return de.PostAll(a);
 }
 public List<CollegeEntity>getAll()
 {
	 return de.getAll();
 }
 public String updateById(CollegeEntity e,Integer a)
 {
	 return de.updateById(e,a);
 }
 public String updateByid(CollegeEntity e,Integer a)
 {
	 return de.updateByid(e,a); 
 }
 public String deletebyid(Integer a)
 {
	 return de.deletebyid(a);
 }
 public String DeleteAll()
 {
	 return de.DeleteAll();
 }
}
