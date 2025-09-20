package ru.netology.services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FrilanceWorkServiceTest {

    private final FrilanceWorkService service = new FrilanceWorkService();

    @Test
    void testCalculateTypicalCase1() {
        int result = service.calculate(10000, 3000, 20000);
        assertEquals(3, result);
    }

    @Test
    void testCalculateTypicalCase2() {
        int result = service.calculate(100000, 60000, 150000);
        assertEquals(2, result);
    }

}