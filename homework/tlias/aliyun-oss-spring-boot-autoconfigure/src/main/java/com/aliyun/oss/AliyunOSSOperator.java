package com.aliyun.oss;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.OSSClientBuilder;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.models.PutObjectResult;
import com.aliyun.sdk.service.oss2.transport.BinaryData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class AliyunOSSOperator {
    public AliyunOSSOperator(AliyunOSSProperties aoproperties){
        this.aoproperties=aoproperties;
    }
    AliyunOSSProperties aoproperties;
    public String upload(byte[] content, String originalFilename) throws Exception {
        // 从环境变量读取密钥
        EnvironmentVariableCredentialsProvider credentialsProvider =
                new EnvironmentVariableCredentialsProvider();

        // 构建客户端
        OSSClient client = OSSClient.newBuilder()
                .credentialsProvider(credentialsProvider)
                .endpoint(aoproperties.getEndpoint())
                .region(aoproperties.getRegion())
                .build();

        // 生成文件名路径
        String dir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM"));
        String suffix = "";
        int index = originalFilename.lastIndexOf(".");
        if (index > 0) {
            suffix = originalFilename.substring(index);
        }
        String newFileName = UUID.randomUUID() + suffix;
        String objectName = dir + "/" + newFileName;

        try {
            // 构造上传请求
            PutObjectRequest request = PutObjectRequest.newBuilder()
                    .bucket(aoproperties.getBucketName())
                    .key(objectName)
                    .body(BinaryData.fromBytes(content))
                    .build();

            // 执行上传
            PutObjectResult result = client.putObject(request);

            // 返回公网访问地址
            return aoproperties.getEndpoint().replace("https://", "https://" + aoproperties.getBucketName() + ".") + "/" + objectName;
        } finally {
            if (client != null) {
                client.close();
            }
        }
    }
}