package mn.edu.must.sqat;

// ЛАБ 11 — B1 + B2: яг утгын assertion + зааг утгын тестүүд.

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    static final double EPS = 1e-9;
    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() { calc = new ScholarshipCalculator(); }

    // ---- letterGrade: яг үсэг ----

    @Test
    void letterGrade_exactLetters() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    // ---- gpa: яг голч ----

    @Test
    void gpa_exactValues() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), EPS);   // (4+3)/2
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), EPS);   // (2+1)/2
        assertEquals(0.0, calc.gpa(new double[]{40}), EPS);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    // ---- scholarship: яг хувь ----

    @Test
    void scholarship_exactPercents() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    // ================= B2: ЗААГ УТГЫН ТЕСТҮҮД =================

    @Test
    void letterGrade_boundaries() {
        assertEquals("A", calc.letterGrade(100));
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));
        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
        assertEquals("F", calc.letterGrade(0));
    }

    @Test
    void letterGrade_justOutsideRange_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-0.01));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(100.01));
    }

    // gpa-гийн switch-ийн бүх үсэг тус тусдаа
    @Test
    void gpa_eachLetterSwitchBranch() {
        assertEquals(4.0, calc.gpa(new double[]{90}), EPS);
        assertEquals(3.0, calc.gpa(new double[]{80}), EPS);
        assertEquals(2.0, calc.gpa(new double[]{70}), EPS);
        assertEquals(1.0, calc.gpa(new double[]{60}), EPS);
        assertEquals(0.0, calc.gpa(new double[]{59.99}), EPS);
    }

    @Test
    void gpa_averagesOverAllScores() {
        assertEquals(2.0, calc.gpa(new double[]{100, 80, 70, 60, 0}), EPS);   // (4+3+2+1+0)/5 = 2
        assertEquals(4.0, calc.gpa(new double[]{90, 100}), EPS);
        assertEquals(2.0, calc.gpa(new double[]{90, 59.99}), EPS);
    }

    @Test
    void gpa_invalidScoreInArray_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{90, 101}));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{-1}));
    }

    @Test
    void scholarship_tier100_boundaries() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));     // кредит нэгээр дутуу
        assertEquals(70, calc.scholarship(3.79, 15, false));    // голч бага зэрэг дутуу
        assertEquals(100, calc.scholarship(4.0, 15, false));
    }

    @Test
    void scholarship_tier70_boundaries() {
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));
        assertEquals(50, calc.scholarship(3.39, 12, false));
        assertEquals(70, calc.scholarship(3.79, 14, false));
    }

    @Test
    void scholarship_tier50_boundaries() {
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(50, calc.scholarship(3.39, 100, false));
        assertEquals(0, calc.scholarship(2.99, 20, false));
    }

    @Test
    void scholarship_violationAlwaysZero() {
        assertEquals(0, calc.scholarship(3.8, 15, true));
        assertEquals(0, calc.scholarship(3.4, 12, true));
        assertEquals(0, calc.scholarship(3.0, 0, true));
    }

    @Test
    void scholarship_inputLimits() {
        assertEquals(0, calc.scholarship(0, 0, false));        // доод хязгаар хүчинтэй
        assertEquals(100, calc.scholarship(4, 15, false));     // дээд хязгаар хүчинтэй
        assertEquals(50, calc.scholarship(3.0, 0, false));     // credits = 0 хүчинтэй
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.01, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.01, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
        // оролтын шалгалт сахилгын зөрчлөөс ӨМНӨ хийгддэг
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(5, 10, true));
    }
}
