package org.example.tlias.controller;

import jakarta.websocket.server.PathParam;
import lombok.extern.slf4j.Slf4j;
import org.example.tlias.anno.OperateLogAnno;
import org.example.tlias.pojo.ClazzQueryParam;
import org.example.tlias.pojo.Result;
import org.example.tlias.pojo.Student;
import org.example.tlias.pojo.StudentQueryParam;
import org.example.tlias.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;
    @GetMapping
    public Result pageQuery(StudentQueryParam param){
        log.info("分页查询班级列表的第{}页，每页共{}条数据name:{},degree:{},clazzId:{}",param.getPage(),param.getPageSize(),param.getName(),param.getDegree(),param.getClazzId());
        return Result.success(studentService.pageQuery(param));
    }
    @PostMapping
    @OperateLogAnno
    public Result add(@RequestBody Student student){
        log.info("添加学员:{}",student);
        studentService.add(student);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("通过id查找学员:{}",id);
        return Result.success(studentService.findById(id));
    }
    @OperateLogAnno
    @PutMapping
    public Result update(@RequestBody Student stu){
        log.info("更新学员信息:{}",stu);
        studentService.update(stu);
        return Result.success();
    }
    @OperateLogAnno
    @DeleteMapping("/{ids}")
    public Result deleteById(@PathVariable("ids") String ids){
        log.info("批量删除学员:{}",ids);
        studentService.deleteById(Arrays.stream(ids.split(",")).map(Integer::parseInt).toList());
        return Result.success();
    }
    @OperateLogAnno
    @PutMapping("/violation/{id}/{score}")
    public Result violationTackle(@PathVariable("id") Integer id,@PathVariable("score") Integer score){
        studentService.violationTackle(id,score);
        return Result.success();
    }
}
