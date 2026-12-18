package org.example.tlias.service.impl;

import org.example.tlias.mapper.EmpMapper;
import org.example.tlias.pojo.JobData;
import org.example.tlias.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    EmpMapper empMapper;
    @Override
    public JobData getJobData() {
        JobData jobData=new JobData();
        List<Map<String, Object>> data= empMapper.countEmpJobData();
        jobData.setJobList(data.stream().map(set->(String)set.get("pos")).toList());
        jobData.setDataList(data.stream().map(set->(Long)set.get("total")).toList());
        return jobData;
    }

    @Override
    public List<Map<String, Long>> getGenderData() {
        return empMapper.countEmpGenderData();
    }
}
