package com.adventofcode2026;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws IOException {
        // treeMap is sorted by default
        var countPerNumber =
                Files
                        .lines(Paths.get("src/main/resources/input.txt"))
                        .map(Integer::parseInt)
                        .collect(Collectors.groupingBy(e -> e, Collectors.counting()));


        var result = countPerNumber.entrySet().stream()
                .sorted(new ByValueComparator<>())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (acc, next) -> acc * next);

        System.out.println(result);


    }

    public static class ByValueComparator<K,V extends Comparable<V>> implements Comparator<Map.Entry<K, V>>{

        @Override
        public int compare(Map.Entry<K, V> o1, Map.Entry<K, V> o2) {
            return -o1.getValue().compareTo(o2.getValue());
        }
    }



}
