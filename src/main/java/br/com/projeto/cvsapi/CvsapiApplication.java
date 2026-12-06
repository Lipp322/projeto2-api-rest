package br.com.projeto.cvsapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CvsapiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CvsapiApplication.class, args);
    }

}
