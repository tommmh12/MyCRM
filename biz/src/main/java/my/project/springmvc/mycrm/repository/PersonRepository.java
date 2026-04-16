package my.project.springmvc.mycrm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import my.project.springmvc.mycrm.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByFirstNameContainingIgnoreCaseOrMiddleLastNameContainingIgnoreCase(
              String firstName,
              String middleLastName);
}
