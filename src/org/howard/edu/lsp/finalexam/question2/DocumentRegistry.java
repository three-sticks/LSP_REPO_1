package org.howard.edu.lsp.finalexam.question2;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Singleton registry that keeps the application-wide count of generated documents.
 */
public final class DocumentRegistry {

    private static final DocumentRegistry INSTANCE = new DocumentRegistry();

    private final AtomicInteger documentCount = new AtomicInteger();

    /** Private constructor prevents direct instantiation. */
    private DocumentRegistry() { }

    /**
     * Returns the single shared registry instance.
     *
     * @return the registry
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /** Records one successfully generated document. */
    public void recordDocument() {
        documentCount.incrementAndGet();
    }

    /**
     * Returns the application-wide document count.
     *
     * @return number of documents generated so far
     */
    public int getDocumentCount() {
        return documentCount.get();
    }
}
