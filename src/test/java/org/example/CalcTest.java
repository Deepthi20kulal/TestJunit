package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static junit.framework.Assert.*;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

class CalcTest {

    @Test
    void addnum() {
        Calc calc = new Calc();
        int res = calc.add(2, 3);
        assertEquals(5, res);
    }

    @Test
    @DisplayName("CHECK GRTR")
    void test() {
        assertTrue(5 > 2);
    }

    @Test
    @DisplayName("CHECK SMLR")
    void test1() {
        assertFalse(5 < 2);
    }

    @Test
    @DisplayName("CHECK EQUALS")
    @Disabled("Feature not ready yet")
    void test2() {
        assertEquals(3, 3);
    }

    @TestFactory
    Collection<DynamicTest> dynamictest() {
        return Arrays.asList(
                dynamicTest("1st dynamic test", () -> assertEquals(3, 3)),
                dynamicTest("2st dynamic test", () -> assertTrue(4 > 3))
        );
    }


    @ParameterizedTest //runs same test mul times
    @ValueSource(ints = {1, 2, 3, 4, 5})
        //input values
    void testpositive(int num) {
        Assertions.assertTrue(num > 0);
    }


    @Test
    @Tag("unit")
    @Tag("fast")
    void fastUnitTest() {
        System.out.println("this is unit test");    }
    //mvn test -Dgroups=unit


    @Nested
    @DisplayName("Subtraction Tests")
    class SubtractionTests {

        @BeforeEach
        void beforeEach() {
            System.out.println("Running subtraction test...");
        }

        @Test
        void subtractPositiveNumbers() {
            System.out.println("positive sub");
            assertEquals(1,(2-1) );
        }

        @Test
        void subtractNegativeNumbers() {
            System.out.println("Negative sub");
            assertEquals(-1, (-3- (-2)));
        }
    }

}
