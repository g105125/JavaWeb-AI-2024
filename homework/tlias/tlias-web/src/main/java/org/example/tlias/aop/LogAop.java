package org.example.tlias.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.tlias.mapper.EmpLoginLogmapper;
import org.example.tlias.mapper.OperateLogMapper;
import org.example.tlias.pojo.*;
import org.example.tlias.utils.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LogAop {
    @Autowired
    OperateLogMapper operateLogMapper;
    @Autowired
    private EmpLoginLogmapper empLoginLogMapper;

    @Around("execution(* org.example.tlias.controller.LoginController.login(..))")
    public Object loginLogAround(ProceedingJoinPoint pjp) throws Throwable {
        LocalDateTime loginTime=LocalDateTime.now();
        Long beginTime=System.currentTimeMillis();
        Result result=(Result)pjp.proceed();
        Long endTime=System.currentTimeMillis();
        Object[]params=pjp.getArgs();
        Emp emp=(Emp)params[0];
        EmpLoginLog empLoginLog=new EmpLoginLog();
        empLoginLog.setLoginTime(loginTime);
        empLoginLog.setCostTime(endTime-beginTime);
        empLoginLog.setIsSuccess(result.getCode());
        empLoginLog.setUsername(emp.getUsername());
        empLoginLog.setPassword(emp.getPassword());
        if(empLoginLog.getIsSuccess()==1) empLoginLog.setJwt(((LoginInfo)result.getData()).getToken());
        empLoginLogMapper.insert(empLoginLog);
        return result;
        }
    @Around("@annotation(org.example.tlias.anno.OperateLogAnno)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        Long beginTime=System.currentTimeMillis();


        Object result=pjp.proceed();

        Long endTime=System.currentTimeMillis();

        Integer operateEmpId=getCurrentUserId();
        Long costTime=endTime-beginTime;
        LocalDateTime operateTime = LocalDateTime.now();
        String className=pjp.getTarget().getClass().getName();
        String methodName=pjp.getSignature().getName();
        String methodParams= Arrays.toString(pjp.getArgs());
        String returnValue=result.toString();
        OperateLog operateLog=new OperateLog(null,operateEmpId,operateTime,className,methodName,methodParams,returnValue,costTime,null);
        operateLogMapper.insert(operateLog);
        log.info("记录操作日志：{}",operateLog);
        CurrentHolder.remove();
        return result;
    }

    public Integer getCurrentUserId(){
        return CurrentHolder.getCurrentId();
    }
}
