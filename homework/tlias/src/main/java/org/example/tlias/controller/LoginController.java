package org.example.tlias.controller;


import lombok.extern.slf4j.Slf4j;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.LoginInfo;
import org.example.tlias.pojo.Result;
import org.example.tlias.service.LoginService;
import org.example.tlias.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    LoginService loginService;
    @PostMapping
    public Result login(@RequestBody Emp emp){
        log.info("登录:{}",emp);
        LoginInfo loginInfo=loginService.login(emp);
        if(loginInfo==null)return Result.error("用户名或密码错误");
        return Result.success(loginInfo);
    }
}
