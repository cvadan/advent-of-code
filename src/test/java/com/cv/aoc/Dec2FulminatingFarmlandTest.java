package com.cv.aoc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static java.util.Objects.requireNonNull;
import static org.assertj.core.api.Assertions.assertThat;

class Dec2FulminatingFarmlandTest {

    private final Dec2FulminatingFarmland sut = new Dec2FulminatingFarmland();

    @ParameterizedTest
    @CsvSource(value = "obbvb,16")
    public void testPart1Manual(String program, int expected) {
        assertThat(sut.part1(program)).isEqualTo(expected);
    }

    @Test
    public void testPart1File(String fileName, int expected) throws IOException {
        assertThat(sut.part1(readInput("2-input.txt"))).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(value = {"rybryb-32", "vrvbvg-33", "groovyyoyo-55", "roygbvroygbvroygbv-103"}, delimiter = '-')
    public void testPart2Manual(String program, int expected) {
        assertThat(sut.part2(program)).isEqualTo(expected);
    }

    @Test
    public void testPart2File() throws IOException {
        assertThat(sut.part2(readInput("2-input.txt"))).isEqualTo(5539);
    }

    private String readInput(String fileName) throws IOException {
        try (var stream = requireNonNull(getClass().getResourceAsStream(fileName))) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

}