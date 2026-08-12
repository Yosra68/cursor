package com.example.bank.cucumber;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * این کلاس خودش هیچ کد تستی ندارد؛ فقط به JUnit 5 Platform می‌گوید:
 * "موتور Cucumber را فعال کن، فایل‌های .feature را از پوشه‌ی src/test/resources/features بردار
 * (که روی classpath مثل یک 'package' به نام features دیده می‌شود)، و برای پیدا کردن step definition
 * ها در پکیج com.example.bank و زیرپکیج‌هایش بگرد."
 *
 * برای اجرا: mvn test
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.example.bank")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
public class RunCucumberTest {
}
