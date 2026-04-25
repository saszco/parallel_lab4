package org.example.task3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinCommonWordsFinder {

    private final List<String> documents;

    public ForkJoinCommonWordsFinder(List<String> documents) {
        this.documents = documents;
    }

    public Set<String> findCommonWords() {
        if (documents.isEmpty()) return new HashSet<>();

        List<Set<String>> wordSets = ForkJoinPool.commonPool()
                .invoke(new TokenizeTask(documents, 0, documents.size()));

        return ForkJoinPool.commonPool()
                .invoke(new IntersectTask(wordSets, 0, wordSets.size()));
    }

    private static class TokenizeTask extends RecursiveTask<List<Set<String>>> {

        private final List<String> docs;
        private final int from;
        private final int to;

        TokenizeTask(List<String> docs, int from, int to) {
            this.docs = docs;
            this.from = from;
            this.to   = to;
        }

        @Override
        protected List<Set<String>> compute() {
            if (to - from == 1) {
                List<Set<String>> result = new ArrayList<>(1);
                result.add(SequentialCommonWordsFinder.tokenize(docs.get(from)));
                return result;
            }

            int mid = from + (to - from) / 2;
            TokenizeTask left  = new TokenizeTask(docs, from, mid);
            TokenizeTask right = new TokenizeTask(docs, mid, to);

            left.fork();
            List<Set<String>> rightResult = right.compute();
            List<Set<String>> leftResult  = left.join();

            List<Set<String>> merged = new ArrayList<>(leftResult.size() + rightResult.size());
            merged.addAll(leftResult);
            merged.addAll(rightResult);
            return merged;
        }
    }

    private static class IntersectTask extends RecursiveTask<Set<String>> {

        private final List<Set<String>> sets;
        private final int from;
        private final int to;

        IntersectTask(List<Set<String>> sets, int from, int to) {
            this.sets = sets;
            this.from = from;
            this.to   = to;
        }

        @Override
        protected Set<String> compute() {
            if (to - from == 1) {
                return new HashSet<>(sets.get(from));
            }

            int mid = from + (to - from) / 2;
            IntersectTask left  = new IntersectTask(sets, from, mid);
            IntersectTask right = new IntersectTask(sets, mid, to);

            left.fork();
            Set<String> rightResult = right.compute();
            Set<String> leftResult  = left.join();

            leftResult.retainAll(rightResult);
            return leftResult;
        }
    }
}
