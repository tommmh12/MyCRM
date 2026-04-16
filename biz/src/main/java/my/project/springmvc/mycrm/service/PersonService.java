package my.project.springmvc.mycrm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import my.project.springmvc.mycrm.entity.Person;
import my.project.springmvc.mycrm.repository.PersonRepository;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public List<Person> findPersons(String keyword){
        if(keyword == null || keyword.trim().isEmpty()){
            return personRepository.findAll();
        }
        return personRepository.findByFirstNameContainingIgnoreCaseOrMiddleLastNameContainingIgnoreCase(keyword, keyword);
    }

    public void savePerson(Person person){
        personRepository.save(person);
    }

    
}
