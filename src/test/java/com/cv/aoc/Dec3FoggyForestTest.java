package com.cv.aoc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import static java.util.Objects.requireNonNull;
import static org.assertj.core.api.Assertions.assertThat;

class Dec3FoggyForestTest {

    private final Dec3FoggyForest sut = new Dec3FoggyForest();

    @ParameterizedTest
    @MethodSource("part1ManualTests")
    public void testPart1Manual(String grid, int expectedSquares) {
        assertThat(sut.part1(grid)).isEqualTo(expectedSquares);
    }

    @Test
    public void testPart1Input() throws IOException {
        assertThat(sut.part1(readInput())).isEqualTo(281);
    }

    @ParameterizedTest
    @MethodSource("part2ManualTests")
    public void testPart2Manual(String grid, int expectedSquares) {
        assertThat(sut.part2(grid)).isEqualTo(expectedSquares);
    }

    @Test
    public void testPart2Input() throws IOException {
        assertThat(sut.part2(readInput())).isEqualTo(944);
    }

    private static Stream<Arguments> part1ManualTests() {
        return Stream.of(
                Arguments.of("""
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """, 1),
                Arguments.of("""
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                        """, 1),
                Arguments.of("""
                        #####
                        #####
                        #####
                        #####
                        #####
                        """, 30),
                Arguments.of("""
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                        """, 5));
    }

    private static Stream<Arguments> part2ManualTests() {
        return Stream.of(
                Arguments.of(
                        """
                                .#...
                                ....#
                                .....
                                #....
                                ...#.
                                """, 1),
                Arguments.of("""
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                        """, 1),
                Arguments.of(
                        """
                                ....#..
                                .......
                                #......
                                .......
                                ......#
                                .......
                                ..#....
                                """, 1),
                Arguments.of("""
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                        """, 6),
                Arguments.of("""
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..
                        """, 6),
                Arguments.of("""
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                        """, 5),
                Arguments.of("""
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        """, 196)

        );
    }

    private String readInput() throws IOException {
        try (var stream = requireNonNull(getClass().getResourceAsStream("3-input.txt"))) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

}