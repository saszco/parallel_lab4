package org.example.task4;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinDocumentSearcher {

    private static final int THRESHOLD = 4;

    private final List<Document> documents;
    private final Set<String> keywords;
    private final int minMatches;

    public ForkJoinDocumentSearcher(List<Document> documents, Set<String> keywords, int minMatches) {
        this.documents  = documents;
        this.keywords   = keywords;
        this.minMatches = minMatches;
    }

    public List<Document> search() {
        return ForkJoinPool.commonPool().invoke(new SearchTask(documents, 0, documents.size()));
    }

    private class SearchTask extends RecursiveTask<List<Document>> {

        private final List<Document> docs;
        private final int from;
        private final int to;

        SearchTask(List<Document> docs, int from, int to) {
            this.docs = docs;
            this.from = from;
            this.to   = to;
        }

        @Override
        protected List<Document> compute() {
            if (to - from <= THRESHOLD) {
                return searchDirectly();
            }

            int mid = from + (to - from) / 2;
            SearchTask left  = new SearchTask(docs, from, mid);
            SearchTask right = new SearchTask(docs, mid, to);

            left.fork();
            List<Document> rightResult = right.compute();
            List<Document> leftResult  = left.join();

            List<Document> merged = new ArrayList<>(leftResult.size() + rightResult.size());
            merged.addAll(leftResult);
            merged.addAll(rightResult);
            return merged;
        }

        private List<Document> searchDirectly() {
            SequentialDocumentSearcher searcher =
                    new SequentialDocumentSearcher(docs.subList(from, to), keywords, minMatches);
            return searcher.search();
        }
    }
}
