package com.andy.springdemo.ware;

import com.andy.springdemo.service.impl.MinioService;
import io.minio.MinioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestMinio {
    @Autowired
    private MinioClient minioClient;
    @Autowired
    private MinioService minioService;
//    public void test(){
//        MultipartFile multipartFile = new MockMultipartFile("file", "test.txt", "text/plain", "test".getBytes());
//        File file= new File("C:\\Users\\Administrator\\Desktop\\test\\test.txt");
//        try {
//            FileInputStream fileInputStream = new FileInputStream(file);
//
//                minioClient.putObject(
//                        PutObjectArgs.builder().bucket("demo").object(file()).stream(
//                                        is, file.getSize(), -1)
//                                .contentType(file.getContentType())
//                                .build());
//
//        } catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//    }
}
