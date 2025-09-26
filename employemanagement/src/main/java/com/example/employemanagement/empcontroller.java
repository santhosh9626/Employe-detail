package com.example.employemanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class empcontroller {
   //to call home use this function
@RequestMapping("welcome")
String open(){
 return"log";
}
//ridrect to next page by using firstpage button name
@RequestMapping("oldemploye")
String oldemp(){
    return"info";
}

//agent class
@Autowired 
head h;
@Autowired 
EmailService es;


@RequestMapping("oneplus")
String details(@RequestParam int id,int age,int salery,String name,String date, String email, Model s){
   // System.out.println("heyyy");
   employe e =new employe();
   e.setId(id);
   e.setAge(age);
   e.setSalery(salery);
   e.setName(name);
   e.setDate(date);
   h.save(e);
   s.addAttribute("msg", "salery was succesfully added");
   es.sendEmail(email,"hi "+name, "holllllloshcvjbvxcbvx");
   return"info";
}

@RequestMapping("iphone")
String newemp(Model s){
 s.addAttribute("office",h.findAll());
 return "store";
}

@RequestMapping("/alter/{id}")
 String editdetail(@PathVariable int id,Model m){
    System.out.println("id"+id);
    employe e=h.findById(id).orElse(null);
    m.addAttribute("e", e);
    return "update";
 }

@RequestMapping("edits")
String updateemploye(@RequestParam int id,int age,int salery,String name,String date){
   employe e =h.findById(id).orElse(null);
   e.setAge(age);
   e.setSalery(salery);
   e.setName(name);
   e.setDate(date);
   h.save(e);
   return"redirect:/iphone";
}
@GetMapping("/remove/{id}")
 String remove(@PathVariable int id,Model s){
  h.deleteById(id);
  return "redirect:/iphone";
 }
}
