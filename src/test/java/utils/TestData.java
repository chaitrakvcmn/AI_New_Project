package utils;

import org.testng.annotations.DataProvider;

public class TestData {

    @DataProvider(name = "formData")
    public Object[][] getData() {
        return new Object[][]{
                {"Chaitra", "chai1@gmail.com", "9876543210"},
                {"Ravi", "ravi@gmail.com", "9123456780"},
                {"Priya", "priya@gmail.com", "9988776655"}
        };
    }
}