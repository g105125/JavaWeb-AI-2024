package org.example.tlias.service;

import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.pojo.Result;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam param);

    void add(Emp emp);

    List<Emp> list();

    void delete(List<Integer> idList);

    Emp getInfo(Integer id);

    void update(Emp emp);
}
