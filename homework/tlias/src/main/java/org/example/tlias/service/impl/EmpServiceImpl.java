package org.example.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.tlias.mapper.EmpExprMapper;
import org.example.tlias.mapper.EmpMapper;
import org.example.tlias.pojo.*;
import org.example.tlias.service.EmpLogService;
import org.example.tlias.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    EmpMapper empmapper;
    @Autowired
    EmpExprMapper empexprmapper;
    @Autowired
    EmpLogService emplogservice;
    @Override
    public PageResult<Emp> page(EmpQueryParam param) {
        PageResult<Emp>pageresult=new PageResult<>();
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        Page<Emp>page= (Page<Emp>) empmapper.list(param);
        pageresult.setTotal(page.getTotal());
        pageresult.setRows(page.getResult());
        return pageresult;
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(Emp emp) {
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(emp.getCreateTime());
            empmapper.insert(emp);

            List<EmpExpr>exprList=emp.getExprList();

            if(!(exprList ==null) &&!exprList.isEmpty()){
                exprList.forEach(expr->{
                    expr.setEmpId(emp.getId());
                });
            }
            empexprmapper.insertBatch(exprList);
        } finally {
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), emp.toString());
            emplogservice.insertLog(empLog);
        }
    }

    @Override
    public List<Emp> list() {
        return empmapper.findAll();
    }

    @Override
    @Transactional
    public void delete(List<Integer> idList) {
        empmapper.delete(idList);
        empexprmapper.delete(idList);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empmapper.getById(id);
    }
    @Transactional
    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empmapper.update(emp);
        ArrayList<Integer> tList=new ArrayList<>();
        tList.add(emp.getId());
        empexprmapper.delete(tList);
        List<EmpExpr> ees=emp.getExprList();
        ees.forEach(ee->{
            ee.setEmpId(emp.getId());
        });
        empexprmapper.insertBatch(ees);
    }
}
