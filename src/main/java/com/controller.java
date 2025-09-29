package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;



@RestController
public class controller {
	@GetMapping(value ="/get")
	public String grthello() {
		return "Hello Govarthan";
	}
	@GetMapping(value ="/getname/{a}")
	public String grtName(@PathVariable String a) {
			return "hi "+a;
	}
	@GetMapping(value ="/getLogin")
	public String getLogin(@RequestParam String username,@RequestParam String password) {
		if(username.equals("Onesoft")&&password.equals("onesoft@9094"))
		{
			return "Access verfied";
		}
		else
		{
			return "Access Denied";
		}
	}
	
	@GetMapping(value ="/getmax")
	public Integer getmax(@RequestParam Integer a,@RequestParam Integer b) {
		if(a>b)
		{
			return a;
		}
		else
		{
			return b;
		}
	}
	
	@GetMapping(value ="/getmax1/{a}/{b}")
	public int getmax1(@PathVariable int a,@PathVariable int b) {
		if(a>b)
		{
			return a;
		}
		else
		{
			return b;
		}
	}
	
	@GetMapping(value ="getSingleObject")
	public Employee getvalue(@RequestBody Employee a)
	{
		return a;
	}
	
	@GetMapping(value ="getSingleObjectList")
	public List<Employee> getvaluelist(@RequestBody List<Employee> a)
	{
		return a;
	}
	
	@GetMapping(value ="getSingleObjectListStrm")
	public Employee getvaluemax(@RequestBody List<Employee> a)
	{
		return a.stream().max(Comparator.comparing(Employee::getSalary)).get();
	}
	
	@GetMapping(value ="getSingleObjectListStrm1")
	public List<Employee> getvaluemax25(@RequestBody List<Employee> a)
	{
		return a.stream().filter(x -> x.getSalary()>25000).collect(Collectors.toList());
	}
	
	@GetMapping(value ="getSingleObjectListStrmName")
	public List<Employee> getvaluemaxsort(@RequestBody List<Employee> a)
	{
		return a.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
	}
	
	
	
	@GetMapping(value ="/getList")
	public List<Integer> getList(@RequestParam List<Integer> a) {
		return a;
	}
	
	@GetMapping(value ="/getListadd")
	public int getListadd(@RequestParam List<Integer> a) {
		int sum = 0;
		for(Integer x:a)
		{
			sum = sum+x;
		}
		return sum;
	}
	
	
	
	

}
