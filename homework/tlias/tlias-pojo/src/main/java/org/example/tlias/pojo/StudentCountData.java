package org.example.tlias.pojo;

import lombok.Data;

import java.util.List;

@Data
public class StudentCountData {
    List<String>clazzList;
    List<Long> dataList;
}
