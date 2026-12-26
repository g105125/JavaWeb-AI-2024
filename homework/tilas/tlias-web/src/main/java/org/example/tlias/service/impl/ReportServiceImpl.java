package org.example.tlias.service.impl;

import org.example.tlias.mapper.ClazzMapper;
import org.example.tlias.mapper.EmpMapper;
import org.example.tlias.mapper.StudentMapper;
import org.example.tlias.pojo.JobData;
import org.example.tlias.pojo.StudentCountData;
import org.example.tlias.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ClazzMapper clazzMapper;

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

    @Override
    public StudentCountData getStudentCountData() {
        StudentCountData data=new StudentCountData();
        List<Map<String,Object>>t=clazzMapper.getStudentCountData();
        List<String> clazzList=t.stream().map(map->(String)map.get("clazz_name")).toList();
        List<Long> dataList=t.stream().map(map->(Long)map.get("student_count")).toList();
        data.setClazzList(clazzList);
        data.setDataList(dataList);
        return data;
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.getDegreeData();
    }


}
