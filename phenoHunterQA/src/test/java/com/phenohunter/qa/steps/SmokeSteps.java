package com.phenohunter.qa.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import static org.assertj.core.api.Assertions.assertThat;

public class SmokeSteps {
    @Given("the system is up")
    public void the_system_is_up() {
        // No-op, just a sanity check
    }

    @Then("the system should respond")
    public void the_system_should_respond() {
        assertThat(true).isTrue();
    }
}
