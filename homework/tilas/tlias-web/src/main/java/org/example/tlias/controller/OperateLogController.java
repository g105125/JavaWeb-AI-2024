package org.example.tlias.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.mapper.OperateLogMapper;
import org.example.tlias.pojo.OperateLogQueryParam;
import org.example.tlias.pojo.Result;
import org.example.tlias.service.OperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
@Slf4j
public class OperateLogController {
    @Autowired
    OperateLogService operateLogService;
    @GetMapping("/page")
    public Result page(OperateLogQueryParam param){
        log.info("分页查询操作日志");
        return Result.success(operateLogService.page(param.getPage(),param.getPageSize()));
    }
}
