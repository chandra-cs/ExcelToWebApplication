package com.cs.controller;

import java.io.File;
import java.io.FileInputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cs.entity.Person;
import com.cs.service.ExcelService;

@Controller
public class PersonController {

    @Autowired
    private ExcelService excelService;

    
    @GetMapping("/people")
    public String showPeople(Model model) {
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\chand\\Downloads\\people2.xlsx");
            List<Person> people = excelService.readPeopleFromExcel(fis);
            model.addAttribute("people", people);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "people"; 
    }
    
    
    /*
    @GetMapping("/people")
    public String showPeople(Model model) {
        try {
            File file = new ClassPathResource("people.xlsx").getFile();
            FileInputStream fis = new FileInputStream(file);
            List<Person> people = excelService.readPeopleFromExcel(fis);
            model.addAttribute("people", people);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "people";
    }
    
    */
    
   
}
