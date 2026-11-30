package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.config.MyEnvironment;
import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements CommandLineRunner {
    private static final Logger logger =
            LoggerFactory.getLogger(MyPropRunner.class);
    private final MyPropProperties myPropProperties;
    private final MyEnvironment myEnvironment;

    public MyPropRunner(
            MyPropProperties myPropProperties,
            MyEnvironment myEnvironment) {
        this.myPropProperties = myPropProperties;
        this.myEnvironment = myEnvironment;
    }

    @Override
    public void run(String... args) {
        logger.info("===== MyPropRunner =====");
        logger.info("username : {}", myPropProperties.getUsername());
        logger.info("port : {}", myPropProperties.getPort());
        logger.info("environment : {}", myEnvironment.getMode());
    }
}
