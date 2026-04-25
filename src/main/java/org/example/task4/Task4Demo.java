package org.example.task4;

import org.example.Bench;

import java.util.List;

public class Task4Demo {

    public static void main(String[] args) {
        int[] docCounts = {64, 256, 1024};

        for (int count : docCounts) {
            List<Document> docs = DocumentFactory.generateMixedDocuments(count / 2, count / 2, 500);

            List<Document> seqResult = new SequentialDocumentSearcher(
                    docs, SequentialDocumentSearcher.IT_KEYWORDS, 3).search();
            List<Document> fjResult  = new ForkJoinDocumentSearcher(
                    docs, SequentialDocumentSearcher.IT_KEYWORDS, 3).search();

            double seqAvg = Bench.measure(() -> new SequentialDocumentSearcher(
                    docs, SequentialDocumentSearcher.IT_KEYWORDS, 3).search());
            double fjAvg  = Bench.measure(() -> new ForkJoinDocumentSearcher(
                    docs, SequentialDocumentSearcher.IT_KEYWORDS, 3).search());

            System.out.println("docs: " + count + ", found: " + seqResult.size());
            System.out.printf("  sequential : %.2f ms%n", seqAvg);
            System.out.printf("  forkjoin   : %.2f ms%n", fjAvg);
            System.out.printf("  speedup    : %.2fx%n", seqAvg / Math.max(fjAvg, 0.01));
        }
    }
}
