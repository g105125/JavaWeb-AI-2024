package org.example.tlias.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpLoginLog {
    private Integer id;
    private String username;
    private String password;
    private LocalDateTime loginTime;
    private Integer isSuccess;
    private String jwt;
    private Long costTime;
}
