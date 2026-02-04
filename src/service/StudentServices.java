package service;
import exception.StudentNotFoundException;
import model.Student;

import java.util.*;

public class StudentServices {
    private Map<Integer, Student> students =new HashMap<>();

    public void addStudent(Student student){
        students.put(student.getId(),student);
    }
    public Collection<Student>getAllStudents(){
        return students.values();
    }

    public Student getStudentById(int id)throws StudentNotFoundException{
        if(!students.containsKey(id)){
            throw new StudentNotFoundException("Student not found in this Id: "+id);
        }
        return students.get(id);
    }

    public void deleteStudent(int id) throws StudentNotFoundException{
        if (students.remove(id)==null){
            throw new StudentNotFoundException(
                    "Student has not registered with this ID:" + id
            );
        }
    }
}

