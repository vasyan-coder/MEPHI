package org.mephi;

import org.junit.jupiter.api.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private PrintStream originalOut;
    private InputStream originalIn;

    @BeforeAll
    static void setLocale() {
        Locale.setDefault(Locale.US);
    }

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        originalIn = System.in;
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    private String runWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(in);
        System.setOut(new PrintStream(out, true, StandardCharsets.UTF_8));
        Calculator.main(new String[]{});
        return out.toString(StandardCharsets.UTF_8);
    }

    @Test
    void readsFirstNumber_printsInitialResult() {
        String out = runWithInput("10\nq\n");
        assertTrue(out.contains("Результат: 10.0"));
    }

    @Test
    void readsOperation_andSecondNumber_addsCorrectly() {
        String out = runWithInput("5\n+\n7\nq\n");
        assertTrue(out.contains("Результат: 12.0"));
    }

    @Test
    void readsSecondNumber_multipliesCorrectly() {
        String out = runWithInput("2\n*\n3\nq\n");
        assertTrue(out.contains("Результат: 6.0"));
    }

    @Test
    void printsResult_afterEachStep() {
        String out = runWithInput("2\n+\n2\n-\n1\nq\n");
        assertTrue(out.contains("Результат: 2.0"));
        assertTrue(out.contains("Результат: 4.0"));
        assertTrue(out.contains("Результат: 3.0"));
    }

    @Test
    void divisionByZero_showsError_andKeepsResult() {
        String out = runWithInput("8\n/\n0\nq\n");
        int err = out.indexOf("Ошибка: деление на ноль. Результат не изменён.");
        int before = out.indexOf("Результат: 8.0");
        int after = out.indexOf("Результат: 8.0", before + 1);
        assertTrue(err >= 0);
        assertTrue(before >= 0);
        assertTrue(after > err);
    }

    @Test
    void unsupportedOperation_showsError_andDoesNotChangeResult() {
        String out = runWithInput("2\n^\nq\n");
        assertTrue(out.contains("Ошибка: неподдерживаемая операция."));
        assertTrue(out.contains("Результат: 2.0"));
    }

    @Test
    void resetCommand_c_setsNewFirstNumber_andContinues() {
        String out = runWithInput("100\nc\n50\n+\n25\nq\n");
        assertTrue(out.contains("Результат: 100.0"));
        assertTrue(out.contains("Результат: 50.0"));
        assertTrue(out.contains("Результат: 75.0"));
    }

    @Test
    void invalidFirstNumber_thenValid_readsCorrectly() {
        String out = runWithInput("abc\n10\nq\n");
        assertTrue(out.contains("Некорректное число, попробуйте ещё раз"));
        assertTrue(out.contains("Результат: 10.0"));
    }
}
