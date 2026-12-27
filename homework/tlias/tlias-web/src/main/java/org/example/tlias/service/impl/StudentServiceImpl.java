package org.example.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.tlias.mapper.StudentMapper;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.pojo.Student;
import org.example.tlias.pojo.StudentQueryParam;
import org.example.tlias.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentMapper studentMapper;
    @Override
    public PageResult<Student> pageQuery(StudentQueryParam param) {
        PageResult<Student>pageResult=new PageResult<>();
        PageHelper.startPage(param.getPage(),param.getPageSize());
        Page<Student> p=(Page<Student>)studentMapper.conditionList(param);
        pageResult.setTotal(p.getTotal());
        pageResult.setRows(p.getResult());
        return pageResult;
    }

    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(student.getCreateTime());
        studentMapper.add(student);
    }

    @Override
    public Student findById(Integer id) {
        return studentMapper.findById(id);
    }

    @Override
    public void update(Student stu) {
        stu.setUpdateTime(LocalDateTime.now());
        studentMapper.update(stu);
    }

    @Override
    public void deleteById(List<Integer> ids) {
        studentMapper.deleteById(ids);
    }

    @Override
    public void violationTackle(Integer id, Integer score) {
        studentMapper.updateViolation(id,score);
    }
}
