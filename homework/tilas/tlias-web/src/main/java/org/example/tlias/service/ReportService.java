package org.example.tlias.service;

import org.example.tlias.pojo.JobData;
import org.example.tlias.pojo.StudentCountData;

import java.util.List;
import java.util.Map;

public interface ReportService {

   JobData getJobData();
   List<Map<String,Long>> getGenderData();

    StudentCountData getStudentCountData();

    List<Map<String,Object>>getStudentDegreeData();
}
