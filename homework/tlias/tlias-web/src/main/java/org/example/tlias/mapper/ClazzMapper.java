package org.example.tlias.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.tlias.pojo.Clazz;
import org.example.tlias.pojo.ClazzQueryParam;
import org.example.tlias.pojo.StudentCountData;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClazzMapper {
    void add(Clazz clazz);

    List<Clazz> list();

    List<Clazz> conditionList(ClazzQueryParam param);

    void deleteById(Integer id);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    List<Map<String,Object>> getStudentCountData();
}
