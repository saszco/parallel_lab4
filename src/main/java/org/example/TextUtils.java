package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TextUtils {

    private static final String[] VOCABULARY = {
        // IT-domain words
        "algorithm", "software", "hardware", "network", "database",
        "programming", "computer", "data", "system", "technology",
        "internet", "protocol", "server", "client", "code",
        "framework", "library", "api", "cloud", "security",
        "application", "interface", "module", "function", "class",
        "object", "method", "variable", "array", "string",
        "thread", "process", "memory", "cache", "buffer",
        "encryption", "authentication", "authorization", "firewall", "router",
        "machine", "learning", "intelligence", "analysis", "structure",
        "language", "compiler", "interpreter", "runtime", "kernel",
        // General English words
        "the", "is", "and", "of", "to", "in", "it", "you", "that", "he",
        "was", "for", "on", "are", "with", "as", "his", "they", "at", "be",
        "have", "from", "one", "had", "by", "words", "but", "not", "what",
        "all", "were", "we", "when", "your", "can", "said", "there", "use",
        "an", "each", "which", "she", "do", "how", "their", "if", "will",
        "up", "other", "about", "out", "many", "then", "them", "these",
        "people", "work", "long", "down", "day", "did", "get", "come",
        "made", "may", "part", "over", "new", "sound", "take", "only",
        "little", "know", "place", "years", "live", "back", "give", "most",
        "very", "after", "things", "just", "name", "good", "sentence",
        "man", "think", "say", "great", "where", "help", "through", "much",
        "before", "line", "right", "too", "means", "old", "any", "same",
        "tell", "boy", "follow", "came", "want", "show", "also", "around",
        "form", "three", "small", "set", "put", "end", "does", "another",
        "well", "large", "need", "big", "high", "such", "turn", "here",
        "why", "ask", "went", "men", "land", "different", "home", "us"
    };

    public static final String[] IT_VOCABULARY = {
        "algorithm", "software", "hardware", "network", "database",
        "programming", "computer", "data", "system", "technology",
        "internet", "protocol", "server", "client", "code",
        "framework", "library", "api", "cloud", "security",
        "application", "interface", "module", "function", "class",
        "object", "method", "variable", "array", "string",
        "thread", "process", "memory", "cache", "buffer",
        "encryption", "authentication", "authorization", "firewall", "router",
        "machine", "learning", "intelligence", "analysis", "structure",
        "language", "compiler", "interpreter", "runtime", "kernel"
    };

    public static final String[] NON_IT_VOCABULARY = {
        "biology", "chemistry", "physics", "mathematics", "history",
        "philosophy", "literature", "music", "art", "sport",
        "cooking", "gardening", "travel", "fashion", "economy",
        "politics", "society", "culture", "nature", "science",
        "animal", "plant", "flower", "mountain", "river",
        "ocean", "forest", "desert", "city", "village",
        "family", "friend", "love", "life", "food",
        "water", "earth", "sky", "sun", "moon",
        "star", "wind", "rain", "snow", "book",
        "story", "poem", "song", "dance", "painting"
    };

    public static String generateText(int wordCount) {
        return generateText(wordCount, VOCABULARY, new Random(42));
    }

    public static String generateText(int wordCount, String[] vocabulary, Random rng) {
        StringBuilder sb = new StringBuilder(wordCount * 8);
        for (int i = 0; i < wordCount; i++) {
            if (i > 0) sb.append(' ');
            sb.append(vocabulary[rng.nextInt(vocabulary.length)]);
        }
        return sb.toString();
    }

    public static List<String> generateDocuments(int count, int wordsPerDoc) {
        List<String> docs = new ArrayList<>(count);
        Random rng = new Random(123);
        for (int i = 0; i < count; i++) {
            docs.add(generateText(wordsPerDoc, VOCABULARY, rng));
        }
        return docs;
    }
}
