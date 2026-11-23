package org.example.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.tlias.mapper.EmpMapper;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.pojo.Result;
import org.example.tlias.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    EmpMapper empmapper;
    @Override
    public PageResult<Emp> page(EmpQueryParam param) {
        PageResult<Emp>pageresult=new PageResult<>();
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        Page<Emp>page= (Page<Emp>) empmapper.list(param);
        pageresult.setTotal(page.getTotal());
        pageresult.setRows(page.getResult());
        return pageresult;
    }
}
