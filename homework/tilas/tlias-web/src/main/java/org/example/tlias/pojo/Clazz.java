package org.example.tlias.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Clazz {
    Integer id;
    String name;
    String room;
    LocalDate beginDate;
    LocalDate endDate;
    Integer masterId;
    String masterName;
    String subject;
    LocalDateTime createTime;
    LocalDateTime updateTime;
    String status;
}
