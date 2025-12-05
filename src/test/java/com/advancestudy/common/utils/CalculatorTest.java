package com.advancestudy.common.utils;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator;
    
    // 각각의 테스트 이전에 먼저 실행, 주로 초기 세팅
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
        System.out.println("@BeforeEach 실행");
    }

    @AfterEach
    void clear() {
        System.out.println("@AfterEach : 각각의 테스트 끝");
    }

    @Test
    @DisplayName("add() 실행")
    void add_success() {

        // Given
        int num1 = 2;
        int num2 = 3;

        // When
        int result = calculator.add(num1, num2);

        // Then
        assertEquals(5, result);

    }

    @Test
    @DisplayName("subtract() 실행")
    void subtract_success() {
        int result = calculator.subtract(5, 3);

        assertEquals(2, result);
    }

    @Test
    @DisplayName("나누기 성공 케이스")
    void  divide_success() {
        int result = calculator.divide(10, 2);

        assertEquals(5, result);
    }

    @Test
    @DisplayName("나누기 실패 케이스 - 0으로 나눌 경우")
    void divide_fail() {
        // 0을 나눌것
        // ArithmeticException 에러가 발생할 것임

        // Given
        int num1 = 10;
        int num2 = 0;

        // When & Then
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(num1, num2));

    }

}