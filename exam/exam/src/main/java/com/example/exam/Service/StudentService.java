package com.example.exam.Service;

import com.example.exam.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> studentArrayList = new ArrayList<>();


    public ArrayList<Student> get() {
        return studentArrayList;
    }

    public void add(Student student) {
        studentArrayList.add(student);
    }

    public boolean update(String id, Student student) {
        for (int i = 0; i < studentArrayList.size(); i++) {
            if (studentArrayList.get(i).getId().equals(id)) {
                studentArrayList.set(i, student);
                return true;
            }
        }
        return false;

    }

    public boolean delete(String id) {
        for (int i = 0; i < studentArrayList.size(); i++) {
            if (studentArrayList.get(i).getId().equals(id)) {
                studentArrayList.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student byName(String name) {
        for (int i = 0; i < studentArrayList.size(); i++) {
            if (studentArrayList.get(i).getName().equals(name)) {
                return studentArrayList.get(i);
            }
        }
        return null;
    }


    public ArrayList<Student> allStudent(String major) {
        ArrayList<Student>allStudent=new ArrayList<>();
        for (int i = 0; i < studentArrayList.size(); i++) {
            if (studentArrayList.get(i).getMajor().equals(major)) {
                allStudent.add(studentArrayList.get(i));
            }
        }
        return allStudent;
    }









}
