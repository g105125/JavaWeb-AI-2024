package org.example.tlias.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.pojo.Result;
import org.example.tlias.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    ReportService reportService;
    @GetMapping("/empJobData")
    public Result getJobData(){
        log.info("查询职位员工人数统计信息");
        return Result.success(reportService.getJobData());
    }
    @GetMapping("/empGenderData")
    public Result getGenderData(){
        log.info("查询性别员工人数统计信息");
        return Result.success(reportService.getGenderData());
    }
    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        log.info("查询各班级学生人数统计情况");
        return Result.success(reportService.getStudentCountData());
    }
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("查询各学历学员人数统计情况");
        return Result.success(reportService.getStudentDegreeData());
    }
}
