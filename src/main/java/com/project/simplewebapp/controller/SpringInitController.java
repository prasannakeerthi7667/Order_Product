package com.project.simplewebapp.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class SpringInitController {

    @Value("${spring.application.version}")
    private String appVersion;

    @GetMapping("/hello")
    public String hello(){
        log.info("Hello endpoint was called");
        return "hello";
    }

    @GetMapping("/version")
    public String getVersion(){
        log.info("Version endpoint was called with version: {}", appVersion);
        return appVersion; 
    }
    
}
