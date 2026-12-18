package org.example.tlias.service;

import org.example.tlias.pojo.JobData;

import java.util.List;
import java.util.Map;

public interface ReportService {

   JobData getJobData();
   List<Map<String,Long>> getGenderData();
}
