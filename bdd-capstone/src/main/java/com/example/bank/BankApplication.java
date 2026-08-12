package com.example.bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * نقطه‌ی شروع اپلیکیشن Spring Boot. در تست‌های Cucumber، همین کلاس به عنوان
 * "کانتکست ریشه" برای بالا آوردن ApplicationContext استفاده می‌شود
 * (نگاه کن به CucumberSpringConfiguration در src/test).
 */
@SpringBootApplication
public class BankApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankApplication.class, args);
    }
}
