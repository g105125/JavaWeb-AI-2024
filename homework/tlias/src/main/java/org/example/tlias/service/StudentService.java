package org.example.tlias.service;

import org.example.tlias.pojo.PageResult;
import org.example.tlias.pojo.Student;
import org.example.tlias.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> pageQuery(StudentQueryParam param);

    void add(Student student);

    Student findById(Integer id);

    void update(Student stu);

    void deleteById(List<Integer> ids);

    void violationTackle(Integer id, Integer score);
}
