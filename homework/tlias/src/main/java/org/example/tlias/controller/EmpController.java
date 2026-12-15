package org.example.tlias.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.Result;
import org.example.tlias.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    EmpService empservice;
    @GetMapping
    public Result page(EmpQueryParam param){
        log.info("分页查询员工列表的第{}页，每页共{}条数据{}{}{}{}",param.getPageNum(),param.getPageSize(),param.getName(),
                param.getGender(),param.getBegin(),param.getEnd());
        return Result.success(empservice.page(param));
    }
    @PostMapping
    public Result add(@RequestBody Emp emp){
        empservice.add(emp);
        log.info("添加新员工{}",emp);
        return Result.success();
    }
    @GetMapping("list")
    public Result list(){
        log.info("查询所有员工的信息");
        return Result.success(empservice.list());
    }
}
