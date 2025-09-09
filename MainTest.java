import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class MainTest {

    @Test
    void m1() {
        assertEquals(6, Main.m1(2, 3));
    }

    @Test
    void m2() {
        assertEquals(5, Main.m2(-1, -5));
    }

    @Test
    void m3() {
        assertEquals(0, Main.m3(21, 0));
    }

    @Test
    void m4() {
        assertEquals(0, Main.m4(0, 3));
    }

    @Test
    void m5() {
        assertEquals(-14, Main.m5(-7, 2));
    }

    @Test
    void m6() {
        assertEquals(0, Main.m6(0, 0));
    }

    @Test
    void m7() {
        assertEquals(-1, Main.m7(-1, 1));
    }

    @Test
    void m8() {
        assertEquals(-90, Main.m8(-1, 90));
    }

    @Test
    void m9() {
        assertEquals(-10, Main.m9(-2, 5));
    }

    @Test
    void m10() {
        assertEquals(8, Main.m10(2, 4));
    }

    @Test
    void m11() {assertEquals(-39, Main.m11(-3, 13));
    }

    @Test
    void m12() {
        assertEquals(25, Main.m12(5, 5));
    }

    @Test
    void m13() {
        assertEquals(2, Main.m13(2, 1));
    }
}