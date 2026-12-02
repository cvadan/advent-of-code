package com.cv.aoc;

import java.util.*;

import static java.util.Comparator.comparingInt;

public class Dec1DustyShed {
  int part1(List<Integer> containerIds) {

    return processContainers(containerIds, comparingInt(ContainerIdWithFrequency::frequency).reversed())
            .stream()
            .reduce(1, (a, b) -> a * b);
  }

  int part2(List<Integer> containerIds) {
    return processContainers(containerIds, comparingInt(ContainerIdWithFrequency::frequency))
            .stream()
            .reduce(1, (a, b) -> a * b);
  }

  private List<Integer> processContainers(
          List<Integer> containerIds, Comparator<ContainerIdWithFrequency> comparator) {

    int topContainersCount = 3;
    assert containerIds.size() >= topContainersCount;

    Set<ContainerIdWithFrequency> containers = new HashSet<>();

    containerIds.forEach(containerId -> {
      containers.stream()
              .filter(c -> c.containerId == containerId)
              .findFirst()
              .ifPresentOrElse(
                      c -> {
                        containers.remove(c);
                        containers.add(new ContainerIdWithFrequency(c.containerId, c.frequency + 1));
                      },
                      () -> containers.add((new ContainerIdWithFrequency(containerId, 1))));
    });

    PriorityQueue<ContainerIdWithFrequency> sortedContainers =
            new PriorityQueue<>(topContainersCount, comparator.reversed());
    containers.forEach(container -> {
      sortedContainers.offer(container);
      if (sortedContainers.size() > topContainersCount) {
        sortedContainers.poll();
      }
    });

    return sortedContainers.stream().map(ContainerIdWithFrequency::containerId).toList();
  }

  record ContainerIdWithFrequency(int containerId, int frequency) {
    @Override
    public int hashCode() {
      return containerId;
    }

    @Override
    public boolean equals(Object obj) {
      if (this == obj) return true;
      if (!(obj instanceof ContainerIdWithFrequency other)) return false;
      return containerId == other.containerId;
    }
  }
}
