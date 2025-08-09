package com.example.springboot103.components;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
@Slf4j
public class CronJobSchedule {

    @Scheduled(
            cron = "*/5 * * * * *",
            zone = "Asia/Ho_Chi_Minh") //mỗi 5s 1 lần
    public void logEveryMinuteA() throws InterruptedException {
        log.info("Cron job executed every minute A at : {}", OffsetDateTime.now());
        Thread.sleep(8000); // Giả lập task chạy lâu
        log.info("Cron job A end at: {}", OffsetDateTime.now());
    }

    @Scheduled(
            cron = "*/5 * * * * *",
            zone = "Asia/Ho_Chi_Minh") //mỗi 5s 1 lần
    public void logEveryMinute5(){
        log.info("Cron job executed every minute B at : {}", OffsetDateTime.now());
    }

    // Đúng quy trình là để task A chạy xong mới qua task B
    // Nếu muốn chạy song song 2 cái thì cần cấu hình trong schedulerConfig

    @Scheduled(
            cron = "*/5 * * * * *",
            zone = "Asia/Ho_Chi_Minh") //mỗi 5s 1 lần
    public void triggerTask(){
        log.info("Scheduled task triggered at : {}, {}", OffsetDateTime.now(), Thread.currentThread().getName());
        doAsyncWork();
    }

    @Async
    public void doAsyncWork(){
        log.info("Cron job executed async at : {}", Thread.currentThread().getName());
        try{
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        log.info("Cron job executed async at : {}", Thread.currentThread().getName());
    }
}
