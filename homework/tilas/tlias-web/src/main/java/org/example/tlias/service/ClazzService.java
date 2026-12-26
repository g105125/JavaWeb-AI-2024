package org.example.tlias.service;

import org.example.tlias.pojo.Clazz;
import org.example.tlias.pojo.ClazzQueryParam;
import org.example.tlias.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    void add(Clazz clazz);

    List<Clazz> list();

    PageResult<Clazz> page(ClazzQueryParam param);

    void deleteById(Integer id);

    Clazz getById(Integer id);

    void update(Clazz clazz);
}
