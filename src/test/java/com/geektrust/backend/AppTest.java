package com.geektrust.backend;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

//Integration Tests

@DisplayName("App Test")
class AppTest {

    private App app;
    private PrintStream oldOut;
    private ByteArrayOutputStream baos;

    public AppTest() {
        this.oldOut = System.out;
        this.app = new App();
    }


    @BeforeEach
    public void setup() {
        baos = new ByteArrayOutputStream();
    }

    @Test
    public void Application_Test_With_Input1() throws Exception{
        // Arrange
        String inputFilePath1 = "src/test/java/com/geektrust/backend/resources/testInput1.txt";
        String expectedOutput = "ARRIVAL TRAIN_A ENGINE NDL NDL GHY NJP NGP\n" + //
                                "ARRIVAL TRAIN_B ENGINE NJP GHY AGA BPL PTA\n" + //
                                "DEPARTURE TRAIN_AB ENGINE ENGINE GHY GHY NJP NJP PTA NDL NDL AGA BPL NGP\n";
        // Act
        
        try (PrintStream ps = new PrintStream(baos)) {
            System.setOut(ps);
            app.run(inputFilePath1);
        } finally {
            System.setOut(oldOut);
        }

        // Assert
        String actualOutput = baos.toString();
        Assertions.assertEquals(expectedOutput, actualOutput);
        
    }

    @Test
    public void Application_Test_With_Input2() throws Exception{
        // Arrange
        String inputFilePath2 = "src/test/java/com/geektrust/backend/resources/testInput2.txt";
        String expectedOutput = "ARRIVAL TRAIN_A ENGINE HYB NGP ITJ\n" + //
                                "ARRIVAL TRAIN_B ENGINE NJP PTA\n" + //
                                "DEPARTURE TRAIN_AB ENGINE ENGINE NJP PTA ITJ NGP\n";
        // Act
        
        try (PrintStream ps = new PrintStream(baos)) {
            System.setOut(ps);
            app.run(inputFilePath2);
        } finally {
            System.setOut(oldOut);
        }

        // Assert
        String actualOutput = baos.toString();
        Assertions.assertEquals(expectedOutput, actualOutput);
        
    }

}
