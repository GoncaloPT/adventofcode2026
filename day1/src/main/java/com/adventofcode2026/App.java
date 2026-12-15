package com.adventofcode2026;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws IOException {
        // treeMap is sorted by default
        var countPerNumber = new TreeMap<>(
                Files
                        .lines(Paths.get("src/main/resources/input.txt"))
                        .map(Integer::parseInt)
                        .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
        );

        for (var a : countPerNumber.values()) {
            System.out.println("value is " + a);
        }





    }
}
