package com.nttdata.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.nttdata.stepsdefinitions","com.nttdata.hooks","com.nttdata.core"},
        plugin = {"pretty","html:target/cucumber-report.html"}
)
public class RunnerTest {
}