package refactor_giai_ptb2;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class QuadraticEquationSolverTest {

    @Test
    public void testCalculateDelta() {
        // Delta = b^2 - 4ac
        // 1. a=1, b=-3, c=2 => (-3)^2 - 4*1*2 = 9 - 8 = 1.0
        assertEquals(1.0, QuadraticEquationSolver.calculateDelta(1, -3, 2), 0.0001);
        
        // 2. a=1, b=2, c=1 => 2^2 - 4*1*1 = 4 - 4 = 0.0
        assertEquals(0.0, QuadraticEquationSolver.calculateDelta(1, 2, 1), 0.0001);
        
        // 3. a=1, b=1, c=1 => 1^2 - 4*1*1 = 1 - 4 = -3.0
        assertEquals(-3.0, QuadraticEquationSolver.calculateDelta(1, 1, 1), 0.0001);
    }

    @Test
    public void testSolve_InfiniteSolutions() {
        // a=0, b=0, c=0
        QuadraticEquationSolver.EquationResult result = QuadraticEquationSolver.solve(0, 0, 0);
        assertEquals(QuadraticEquationSolver.EquationResult.Type.INFINITE_SOLUTIONS, result.getType());
        assertNull(result.getX1());
        assertNull(result.getX2());
    }

    @Test
    public void testSolve_NoSolution_Linear() {
        // a=0, b=0, c=5
        QuadraticEquationSolver.EquationResult result = QuadraticEquationSolver.solve(0, 0, 5);
        assertEquals(QuadraticEquationSolver.EquationResult.Type.NO_SOLUTION, result.getType());
    }

    @Test
    public void testSolve_OneSolution_Linear() {
        // a=0, b=2, c=-4 => 2x - 4 = 0 => x = 2.0
        QuadraticEquationSolver.EquationResult result = QuadraticEquationSolver.solve(0, 2, -4);
        assertEquals(QuadraticEquationSolver.EquationResult.Type.ONE_SOLUTION, result.getType());
        assertEquals(2.0, result.getX1(), 0.0001);
        assertNull(result.getX2());
    }

    @Test
    public void testSolve_NoSolution_Quadratic() {
        // a=1, b=1, c=1 => delta < 0
        QuadraticEquationSolver.EquationResult result = QuadraticEquationSolver.solve(1, 1, 1);
        assertEquals(QuadraticEquationSolver.EquationResult.Type.NO_SOLUTION, result.getType());
    }

    @Test
    public void testSolve_DoubleRoot() {
        // a=1, b=-2, c=1 => delta = 0 => x1 = x2 = 1.0
        QuadraticEquationSolver.EquationResult result = QuadraticEquationSolver.solve(1, -2, 1);
        assertEquals(QuadraticEquationSolver.EquationResult.Type.DOUBLE_ROOT, result.getType());
        assertEquals(1.0, result.getX1(), 0.0001);
    }

    @Test
    public void testSolve_TwoDistinctRoots() {
        // a=1, b=-3, c=2 => x1 = 2.0, x2 = 1.0
        QuadraticEquationSolver.EquationResult result = QuadraticEquationSolver.solve(1, -3, 2);
        assertEquals(QuadraticEquationSolver.EquationResult.Type.TWO_DISTINCT_ROOTS, result.getType());
        // Standard formula yields x1 = 2.0 and x2 = 1.0
        assertEquals(2.0, result.getX1(), 0.0001);
        assertEquals(1.0, result.getX2(), 0.0001);
    }

    @Test
    public void testPrintResult_TwoDistinctRoots() {
        QuadraticEquationSolver.EquationResult result = new QuadraticEquationSolver.EquationResult(
                QuadraticEquationSolver.EquationResult.Type.TWO_DISTINCT_ROOTS, 2.34, 1.56);
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        
        try {
            QuadraticEquationSolver.printResult(result);
            String output = outContent.toString();
            assertTrue(output.contains("x1 = 2.3"), "Expected rounded output x1 = 2.3");
            assertTrue(output.contains("x2 = 1.6"), "Expected rounded output x2 = 1.6");
        } finally {
            System.setOut(originalOut);
        }
    }
}
