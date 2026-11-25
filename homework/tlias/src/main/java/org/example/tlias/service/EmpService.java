package org.example.tlias.service;

import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.pojo.Result;

import java.time.LocalDate;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam param);

    void add(Emp emp);
}
