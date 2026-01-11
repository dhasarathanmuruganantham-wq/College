package com.College.Dao;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.College.Entity.CollegeEntity;
import com.College.Repository.CollegeRepostiory;

@Repository
public class CollegeDao {
	@Autowired
	CollegeRepostiory da;
public String PostAll(List<CollegeEntity> a)
{
  da.saveAll(a);
  return "save Successfulley"; 
}
public List<CollegeEntity>getAll()
{
	return da.findAll();
}
public String updateByid(CollegeEntity e,Integer a)
{
	CollegeEntity x=da.findById(a).get();
	x.setName(e.getName());
	x.setAge(e.getAge());
	x.setFees(e.getFees());
	x.setLocation(e.getLocation());
	x.setGender(e.getGender());

	 da.save(x);
	 return "Save Successfulley";
	 
}
public String updateById(CollegeEntity e,Integer a)
{
	CollegeEntity x=da.findById(a).get();
	x.setName(e.getName());
	da.save(x);
	return "Save SuccessFulley";
	
}
public String deletebyid(Integer a)
{
	 da.deleteById(a);
  return "delete Successfulley";	 
}
public String DeleteAll()
{
	da.deleteAll();
	return "deletey Successfulley";
}
}
