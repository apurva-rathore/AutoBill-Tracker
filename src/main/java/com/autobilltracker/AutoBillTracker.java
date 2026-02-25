package com.autobilltracker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class AutoBillTracker {
     private static final Logger logger = LoggerFactory.getLogger(AutoBillTracker.class);

    public static void main(String[] args) {
        SpringApplication.run(AutoBillTracker.class, args);
        logger.info("*********************************************************");
        logger.info("*** AutoBill Tracker Application Started Successfully ***");
        logger.info("*********************************************************");
    }
}