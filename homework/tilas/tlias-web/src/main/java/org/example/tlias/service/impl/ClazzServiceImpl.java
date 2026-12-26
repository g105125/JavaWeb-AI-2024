package org.example.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.tlias.exception.BusinessException;
import org.example.tlias.mapper.ClazzMapper;
import org.example.tlias.mapper.StudentMapper;
import org.example.tlias.pojo.Clazz;
import org.example.tlias.pojo.ClazzQueryParam;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    StudentMapper studentMapper;
    @Autowired
    ClazzMapper clazzmapper;
    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(clazz.getCreateTime());
        clazzmapper.add(clazz);
    }

    @Override
    public List<Clazz> list() {
        return clazzmapper.list();
    }

    @Override
    public PageResult<Clazz> page(ClazzQueryParam param) {
        PageResult<Clazz>pageresult=new PageResult<>();
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        Page<Clazz> page= (Page<Clazz>) clazzmapper.conditionList(param);
        pageresult.setTotal(page.getTotal());
        List<Clazz>clazzs=page.getResult();
        pageresult.setRows(clazzs);
        return pageresult;
    }

    @Override
    public void deleteById(Integer id) {
        if(studentMapper.countByClazzId(id)>0){
            throw new BusinessException("班级下有学员，不能直接删除~");
        }
        clazzmapper.deleteById(id);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzmapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzmapper.update(clazz);
    }



}
