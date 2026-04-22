package DivisionIntothreadsTest;

import divisionIntoThreads.DivisionIntoThreads;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DivisionIntothreadsTest {

    @Test
    void testTaskDivision() {
        DivisionIntoThreads divider = new DivisionIntoThreads();
        List<int[]> packages = divider.taskDivision(100,4);

        assertEquals(4, packages.size());

        // Intervalos esperados
        assertArrayEquals(new int[]{2, 24}, packages.get(0));
        assertArrayEquals(new int[]{25, 49}, packages.get(1));
        assertArrayEquals(new int[]{50, 74}, packages.get(2));
        assertArrayEquals(new int[]{75, 100}, packages.get(3));
    }
    @Test
    void testTaskMoreDivision() {
        DivisionIntoThreads divider = new DivisionIntoThreads();
        List<int[]> packages = divider.taskDivision(777,4);

        assertEquals(4, packages.size());

        // Intervalos esperados
        assertArrayEquals(new int[]{2, 193}, packages.get(0));
        assertArrayEquals(new int[]{194, 387}, packages.get(1));
        assertArrayEquals(new int[]{388, 581}, packages.get(2));
        assertArrayEquals(new int[]{582, 777}, packages.get(3));
    }
    @Test
    void testTaskDivisionThreads() {
        DivisionIntoThreads divider = new DivisionIntoThreads();
        List<int[]> packages = divider.taskDivision(100,10);

        assertEquals(10, packages.size());

        // Intervalos esperados
        assertArrayEquals(new int[]{2, 9}, packages.get(0));
        assertArrayEquals(new int[]{10, 19}, packages.get(1));
        assertArrayEquals(new int[]{20, 29}, packages.get(2));
        assertArrayEquals(new int[]{30, 39}, packages.get(3));
        assertArrayEquals(new int[]{40, 49}, packages.get(4));
        assertArrayEquals(new int[]{50, 59}, packages.get(5));
        assertArrayEquals(new int[]{60, 69}, packages.get(6));
        assertArrayEquals(new int[]{70, 79}, packages.get(7));
        assertArrayEquals(new int[]{80, 89}, packages.get(8));
        assertArrayEquals(new int[]{90, 100}, packages.get(9));
    }
}

