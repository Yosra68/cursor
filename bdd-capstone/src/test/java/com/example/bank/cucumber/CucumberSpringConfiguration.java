package com.example.bank.cucumber;

import com.example.bank.BankApplication;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * این کلاس به هیچ سناریویی مستقیماً مرتبط نیست و هیچ @Given/@When/@Then ندارد.
 * کارش فقط این است: به cucumber-spring می‌گوید "برای این پروژه، از همین تنظیمات Spring Boot
 * (کلاس BankApplication) یک ApplicationContext بساز". بعد از این، Cucumber می‌تواند در
 * step definition ها (مثل AccountSteps) سرویس‌های Spring را تزریق کند.
 */
@CucumberContextConfiguration
@SpringBootTest(classes = BankApplication.class)
public class CucumberSpringConfiguration {
}
