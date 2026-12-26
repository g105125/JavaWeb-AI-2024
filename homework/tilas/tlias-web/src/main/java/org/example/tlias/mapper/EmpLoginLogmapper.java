package org.example.tlias.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.example.tlias.pojo.EmpLoginLog;

@Mapper
public interface EmpLoginLogmapper {
    @Insert("INSERT INTO emp_login_log" +
            " VALUES(#{id},#{username},#{password},#{loginTime},#{isSuccess},#{jwt},#{costTime})")
    public void insert(EmpLoginLog empLoginLog);
}
