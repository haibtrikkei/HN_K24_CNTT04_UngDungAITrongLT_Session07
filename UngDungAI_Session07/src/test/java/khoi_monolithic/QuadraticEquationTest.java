package khoi_monolithic;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class QuadraticEquationTest {

    private void runMainWithInput(String input, ByteArrayOutputStream outContent) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        System.setIn(new ByteArrayInputStream(input.getBytes()));
        System.setOut(new PrintStream(outContent));

        try {
            QuadraticEquation.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    public void testMain_TwoDistinctRoots() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        // Input coefficients: a=1, b=-3, c=2
        String input = "1\n-3\n2\n";
        runMainWithInput(input, outContent);

        String output = outContent.toString();
        // Checking for both dot and comma to accommodate locale-dependent printf differences
        assertTrue(output.contains("x1 = 2.0") || output.contains("x1 = 2,0"), "Output should contain x1 = 2.0 (or 2,0)");
        assertTrue(output.contains("x2 = 1.0") || output.contains("x2 = 1,0"), "Output should contain x2 = 1.0 (or 1,0)");
    }

    @Test
    public void testMain_NoSolution() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        // Input coefficients: a=1, b=1, c=1 (delta = -3 < 0)
        String input = "1\n1\n1\n";
        runMainWithInput(input, outContent);

        String output = outContent.toString();
        assertTrue(output.contains("Phương trình vô nghiệm"), "Output should state the equation has no solution");
    }

    @Test
    public void testMain_LinearOneSolution() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        // Input coefficients: a=0, b=2, c=-4 => 2x - 4 = 0 => x = 2
        String input = "0\n2\n-4\n";
        runMainWithInput(input, outContent);

        String output = outContent.toString();
        assertTrue(output.contains("x = 2.0") || output.contains("x = 2,0"), "Output should contain single root x = 2.0 (or 2,0)");
    }
}
