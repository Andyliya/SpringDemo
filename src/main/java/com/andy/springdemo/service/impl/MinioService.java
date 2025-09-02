package com.andy.springdemo.service.impl;

import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.SetBucketPolicyArgs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class MinioService {
    @Autowired
    private MinioClient minioClient;

    @Value("${minio.bucketName}")
    private String bucketName;

    public void uploadFile(MultipartFile file) throws Exception {
        try (InputStream is = file.getInputStream()) {
            minioClient.putObject(
                    PutObjectArgs.builder().bucket(bucketName).object(file.getOriginalFilename()).stream(
                                    is, file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build());
        }
    }

    public static String uploading(String filePath) throws Exception {
        //3.将图片上传至minio
        //3.1.创建minio链接客户端
        FileInputStream fileInputStream = null;
        fileInputStream =  new FileInputStream(filePath);
        MinioClient minioClient = MinioClient.builder().build();
//                .credentials("minio", "minio123")
//                .endpoint("http://localhost:9000").build();
        //3.2上传
        String fileName = new File(filePath).getName();
        // 检查文件名是否有效
        if (fileName == null || fileName.isEmpty()) {
            throw new IOException("无效的文件名");
        }
        String objectName = fileName; // 使用原始文件名作为对象名
        PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                .object(objectName)//文件名
                .contentType("text/html/png/jpg")//文件类型
                .bucket("image")//桶名词  与minio创建的名词一致
                .stream(fileInputStream, fileInputStream.available(), -1) //文件流
                .build();
        minioClient.putObject(putObjectArgs);

        //设置 Minio 存储桶（bucket）的访问策略（Policy）
        String bucketPolicy = "{"
                + "  \"Version\": \"2012-10-17\","
                + "  \"Statement\": ["
                + "    {"
                + "      \"Effect\": \"Allow\","
                + "      \"Principal\": \"*\","
                + "      \"Action\": [\"s3:GetObject\"],"
                + "      \"Resource\": [\"arn:aws:s3:::" + "image" + "/*\"]"
                + "    }"
                + "  ]"
                + "}";
        //设置为公开
        minioClient.setBucketPolicy(SetBucketPolicyArgs.builder().config(bucketPolicy).build());
        // 得到一个长期链接   返回给前端用于渲染
        String downloadUrl = minioClient.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder().build());
        System.out.println("长期链接" + downloadUrl);

        //删除临时文件
        // 判断文件是否存在
        if(Files.exists(Paths.get(filePath))) {
            try {
                // 删除文件
                Files.delete(Paths.get(filePath));
                System.out.println("临时文件删除成功");
            } catch (IOException e) {
                // 异常处理
                e.printStackTrace();
            }
        } else {
            System.out.println("临时文件不存在");
        }

        return downloadUrl;
    }
}
