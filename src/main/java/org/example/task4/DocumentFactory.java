package org.example.task4;

import org.example.TextUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DocumentFactory {

    public static List<Document> generateMixedDocuments(int itCount, int nonItCount, int wordsPerDoc) {
        List<Document> docs = new ArrayList<>(itCount + nonItCount);
        Random rng = new Random(77);

        for (int i = 0; i < itCount; i++) {
            String content = TextUtils.generateText(wordsPerDoc, TextUtils.IT_VOCABULARY, rng);
            docs.add(new Document("IT Document #" + (i + 1), content));
        }

        for (int i = 0; i < nonItCount; i++) {
            String content = TextUtils.generateText(wordsPerDoc, TextUtils.NON_IT_VOCABULARY, rng);
            docs.add(new Document("Non-IT Document #" + (i + 1), content));
        }

        return docs;
    }

    public static List<Document> generateDocuments(int count, int wordsPerDoc) {
        return generateMixedDocuments(count / 2, count - count / 2, wordsPerDoc);
    }
}
