package com.adventofcode2026;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {


    @ParameterizedTest
    @MethodSource("itShouldGetExpectedKeyOrderingByHigherValueData")
    void itShouldGetExpectedKeyOrderingByHigherValue(Map<Integer, Long> input, Integer expected) {
        var resultList = input
                .entrySet()
                .stream()
                .sorted(new App.ByValueComparator<>())
                .toList();

        System.out.println("resultList:" + resultList);

        assertEquals(expected, resultList.get(0).getKey());

    }

    public static Stream<Arguments> itShouldGetExpectedKeyOrderingByHigherValueData() {
        return Stream.of(
                Arguments.of(Map.of(1, 2L, 2, 3L, 3, 1L), 2),
                Arguments.of(Map.of(1, 2L, 2, 5L, 3, 1L), 2)

        );
    }

}
