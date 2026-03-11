package com.agent;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class AITestAgent {

    public static void main(String[] args) {

        try {

            String prompt = new String(
                    Files.readAllBytes(Paths.get("src/main/resources/prompt.txt"))
            );

            String feature = new String(
                    Files.readAllBytes(Paths.get("src/main/resources/feature_input.txt"))
            );

            String generatedOutput = generateTestCases(prompt, feature);

            Files.write(
                    Paths.get("generated_test_cases.txt"),
                    generatedOutput.getBytes()
            );

            System.out.println("Test cases generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static String generateTestCases(String prompt, String feature) {

        return "AI Generated Test Cases\n\n"
                + "Feature:\n"
                + feature
                + "\n\nTest Cases:\n"
                + "TC001 - Verify search with valid product\n"
                + "TC002 - Verify search with less than 3 characters\n"
                + "TC003 - Verify dynamic suggestions appear\n"
                + "TC004 - Verify clicking suggestion opens product page\n"
                + "TC005 - Verify 'No products found' message\n"
                + "TC006 - Verify search with special characters\n";
    }
}