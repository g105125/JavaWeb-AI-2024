package org.example.tlias.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.tlias.pojo.Clazz;
import org.example.tlias.pojo.ClazzQueryParam;

import java.util.List;

@Mapper
public interface ClazzMapper {
    void add(Clazz clazz);

    List<Clazz> list();

    List<Clazz> conditionList(ClazzQueryParam param);

    void deleteById(Integer id);

    Clazz getById(Integer id);

    void update(Clazz clazz);
}
