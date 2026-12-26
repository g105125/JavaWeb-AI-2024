package org.example.tlias.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.tlias.pojo.Student;
import org.example.tlias.pojo.StudentQueryParam;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    int countByClazzId(Integer id);

    List<Student> conditionList(StudentQueryParam param);

    void add(Student student);

    Student findById(Integer id);

    void update(Student stu);

    void deleteById(List<Integer>ids);

    void updateViolation(Integer id, Integer score);

    List<Map<String, Object>> getDegreeData();

}
