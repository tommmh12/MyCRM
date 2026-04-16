package my.project.springmvc.mycrm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import my.project.springmvc.mycrm.repository.PersonRepository;
import my.project.springmvc.mycrm.service.PersonService;

@Controller
public class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping("/persons")
    public String listPersons(
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model){

        model.addAttribute("persons", personService.findPersons(keyword));
        model.addAttribute("keyword", keyword);
        return "persons/list";
    }
}
