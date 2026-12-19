package org.example.tlias.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.pojo.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result ExceptionHandler(Exception e){
        log.error("出现异常,提示信息{}",e.getMessage());
        return Result.error("服务器异常，请联系管理员");
    }
    @ExceptionHandler
    public Result DuplicateKeyExceptionHandler(DuplicateKeyException e){
        log.error("DuplicateKeyException异常,提示信息{}",e.getMessage());
        return Result.error(e.getMessage().substring(e.getMessage().indexOf("Duplicate entry")).split(" ")[2]+"重复");
    }
    @ExceptionHandler
    public Result BusinessExceptionHandler(BusinessException e){
        log.error("BusinessException:{}",e.getMessage());
        return Result.error(e.getMessage());
    }
}
