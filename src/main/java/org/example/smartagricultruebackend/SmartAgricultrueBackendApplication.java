package org.example.smartagricultruebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.smartagricultruebackend.repository") // 包路径必须和Mapper所在包完全一致
public class SmartAgricultrueBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartAgricultrueBackendApplication.class, args);
    }
}