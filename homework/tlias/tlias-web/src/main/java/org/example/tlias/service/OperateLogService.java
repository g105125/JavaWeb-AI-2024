package org.example.tlias.service;

import org.example.tlias.pojo.OperateLog;
import org.example.tlias.pojo.PageResult;

public interface OperateLogService {
    public PageResult<OperateLog> page(Integer pageNum,Integer pageSize);
}
