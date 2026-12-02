package com.cv.aoc;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import static java.util.Objects.requireNonNull;
import static org.assertj.core.api.Assertions.assertThat;

class Dec1DustyShedTest {

  private final Dec1DustyShed sut = new Dec1DustyShed();

  @ParameterizedTest
  @CsvSource({"1-example.txt, 186276", "1-input.txt, 164978112"})
  public void testPart1(String file, int expected) throws IOException {
    assertThat(sut.part1(processInput(readInput(file)))).isEqualTo(expected);
  }

  @ParameterizedTest
  @CsvSource(value = {"1 2 2 3 3 3 4 4 4 4 | 24"}, delimiter = '|')
  public void testPart1Manual(String input, int expected) {
    assertThat(sut.part1(processInput(input))).isEqualTo(expected);
  }

  @ParameterizedTest
  @CsvSource({"1-example.txt, 193050", "1-input.txt, 115458408"})
  public void testPart2(String file, int expected) throws IOException {
    assertThat(sut.part2(processInput(readInput(file)))).isEqualTo(expected);
  }

  @ParameterizedTest
  @CsvSource(value = {"1 2 2 3 3 3 4 4 4 4 | 6"}, delimiter = '|')
  public void testPart2Manual(String input, int expected) {
    assertThat(sut.part2(processInput(input))).isEqualTo(expected);
  }

  private String readInput(String name) throws IOException {
    try (var stream = requireNonNull(getClass().getResourceAsStream(name))) {
      return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
    }
  }

  private List<Integer> processInput(String input) {
    return Arrays.stream(input.strip().split("\\s+")).map(Integer::parseInt).toList();
  }
}
