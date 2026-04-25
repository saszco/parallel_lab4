package org.example.task4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SequentialDocumentSearcher {

    public static final Set<String> IT_KEYWORDS = new HashSet<>(Arrays.asList(
            "algorithm", "software", "hardware", "network", "database",
            "programming", "computer", "data", "system", "technology",
            "internet", "protocol", "server", "client", "code",
            "framework", "library", "api", "cloud", "security"
    ));

    private final List<Document> documents;
    private final Set<String> keywords;
    private final int minMatches;

    public SequentialDocumentSearcher(List<Document> documents, Set<String> keywords, int minMatches) {
        this.documents  = documents;
        this.keywords   = keywords;
        this.minMatches = minMatches;
    }

    public List<Document> search() {
        List<Document> results = new ArrayList<>();
        for (Document doc : documents) {
            if (matches(doc)) {
                results.add(doc);
            }
        }
        return results;
    }

    boolean matches(Document doc) {
        Set<String> docWords = new HashSet<>(Arrays.asList(doc.getContent().split("\\s+")));
        int hits = 0;
        for (String kw : keywords) {
            if (docWords.contains(kw)) {
                hits++;
                if (hits >= minMatches) return true;
            }
        }
        return false;
    }
}
