package org.example.tlias.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.anno.OperateLogAnno;
import org.example.tlias.pojo.Clazz;
import org.example.tlias.pojo.ClazzQueryParam;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.Result;
import org.example.tlias.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    @Autowired
    ClazzService clazzservice;

    @PostMapping
    @OperateLogAnno
    public Result add(@RequestBody Clazz clazz){
        clazzservice.add(clazz);
        return Result.success();
    }
    @GetMapping
    public Result page(ClazzQueryParam param){
        log.info("分页查询班级列表的第{}页，每页共{}条数据{}{}{}",param.getPageNum(),param.getPageSize(),param.getName(),param.getBegin(),param.getEnd());
        return Result.success(clazzservice.page(param));
    }
    @DeleteMapping("/{id}")
    @OperateLogAnno
    public Result deleteById(@PathVariable Integer id){
        log.info("根据id删除班级，id：{}",id);
        clazzservice.deleteById(id);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询班级的所有信息,id：{}",id);
        return Result.success(clazzservice.getById(id));
    }
    @PutMapping
    @OperateLogAnno
    public Result update(@RequestBody Clazz clazz){
        log.info("更新班级信息,{}",clazz);
        clazzservice.update(clazz);
        return Result.success();
    }
    @GetMapping("/list")
    public Result findAll(){
        log.info("查询所有班级");
        return Result.success(clazzservice.list());
    }
}
