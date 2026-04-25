package org.example.task3;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SequentialCommonWordsFinder {

    private final List<String> documents;

    public SequentialCommonWordsFinder(List<String> documents) {
        this.documents = documents;
    }

    public Set<String> findCommonWords() {
        if (documents.isEmpty()) return new HashSet<>();

        Set<String> common = tokenize(documents.get(0));
        for (int i = 1; i < documents.size(); i++) {
            common.retainAll(tokenize(documents.get(i)));
            if (common.isEmpty()) break;
        }
        return common;
    }

    static Set<String> tokenize(String text) {
        return new HashSet<>(Arrays.asList(text.split("\\s+")));
    }
}
