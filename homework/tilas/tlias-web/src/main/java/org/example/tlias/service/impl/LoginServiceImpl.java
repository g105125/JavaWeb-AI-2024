package org.example.tlias.service.impl;

import org.example.tlias.mapper.EmpMapper;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.LoginInfo;
import org.example.tlias.service.LoginService;
import org.example.tlias.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    EmpMapper empMapper;
    @Override
    public LoginInfo login(Emp emp) {
        Emp emp2=empMapper.selectByUsernameAndPassword(emp);
        LoginInfo loginInfo=null;
        if(emp2!=null){
            Map<String,Object> claims=new HashMap<>();
            claims.put("id",emp2.getId());
            claims.put("username",emp2.getUsername());
            loginInfo=new LoginInfo(emp2.getId(),emp2.getUsername(),emp2.getName(), JwtUtils.generateJwt(claims));
        }
        return loginInfo;
    }
}
