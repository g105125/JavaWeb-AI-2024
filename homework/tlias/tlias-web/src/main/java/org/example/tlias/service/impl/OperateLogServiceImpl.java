package org.example.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.tlias.mapper.OperateLogMapper;
import org.example.tlias.pojo.OperateLog;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.service.OperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OperateLogServiceImpl implements OperateLogService {
    @Autowired
    OperateLogMapper operateLogMapper;
    @Override
    public PageResult<OperateLog> page(Integer pageNum, Integer pageSize) {
        PageResult <OperateLog>pageResult=new PageResult<>();
        PageHelper.startPage(pageNum,pageSize);
        Page<OperateLog> page=(Page<OperateLog>) operateLogMapper.findAll();
        pageResult.setRows(page.getResult());
        pageResult.setTotal(page.getTotal());
        return pageResult;
    }
}
