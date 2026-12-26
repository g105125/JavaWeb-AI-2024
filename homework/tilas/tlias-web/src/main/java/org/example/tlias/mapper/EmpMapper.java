package org.example.tlias.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    List<Emp> list(EmpQueryParam param);
    void insert(Emp emp);

    List<Emp> findAll();

    void delete(List<Integer> idList);

    Emp getById(Integer id);

    void update(Emp emp);

    List<Map<String,Object>> countEmpJobData();

    List<Map<String,Long>> countEmpGenderData();

    int countByDeptId(Integer id);

    Emp selectByUsernameAndPassword(Emp emp);
}
