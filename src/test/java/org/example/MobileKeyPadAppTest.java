package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class MobileKeyPadAppTest {
    private static Stream<Arguments> inputValidationList() {
        return Stream.of(
                Arguments.of("4444", true),
                Arguments.of("5098", true),
                Arguments.of("509", false),
                Arguments.of("23567", false),
                Arguments.of("1a2a", false),
                Arguments.of("abcd12", false),
                Arguments.of("34$2", false),
                Arguments.of("2341&", false),
                Arguments.of("2 3 ", false),
                Arguments.of(null, false),
                Arguments.of("", false)
        );
    }

    private static Stream<Arguments> testDataForKeyPadApp() {
        return Stream.of(
                Arguments.of("4663", "home"),
                Arguments.of("5098", ""),
                Arguments.of("1897", ""),
                Arguments.of("2665", "cool"),
                Arguments.of("4263", "game")
        );
    }

    @ParameterizedTest
    @MethodSource("inputValidationList")
    void validateInput(String input, boolean result) {
        var actualResult = MobileKeyPadApp.validateInput(input);
        assertEquals(result, actualResult);
    }

    @ParameterizedTest
    @MethodSource("testDataForKeyPadApp")
    void findMatchingWord(String input, String expectedResult) {
        var actualResult = MobileKeyPadApp.findMatchingWord(input);
        assertEquals(expectedResult, actualResult);
    }
}