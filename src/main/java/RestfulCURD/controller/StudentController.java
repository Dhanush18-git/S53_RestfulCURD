package RestfulCURD.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import RestfulCURD.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {
    @GetMapping("/{id}")
    public Student getData(@PathVariable int id) {
        Student s = new Student();
        s.setId(id);
        s.setName("Dhanush");
        s.setCgpa(9.09);
        s.setDropout(false);
        return s;
    }
    @PostMapping("/add")
    public String addStudent(@RequestBody Student s) {
        return "Data added:\n" +
               "Student Id = " + s.getId() + "\n" +
               "Student Name = " + s.getName() + "\n" +
               "Student CGPA = " + s.getCgpa() + "\n" +
               "Student dropout status = " + s.isDropout();
    }
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteStudent(@PathVariable int id){
	return ResponseEntity.ok("Student data "+id+" deleted");
}
@PutMapping("/update/{name}")
public String updateStudent(@PathVariable String name,@RequestBody Student s) {
	s.setName(name);
	return "Student Id updated" + s.getId() +"\n"+
            "Student Name "+s.getName()+"\n"+
			"Student CGPA" + s.getCgpa()+"\n"+
            "Student dropout Status"+s.isDropout();
}
}