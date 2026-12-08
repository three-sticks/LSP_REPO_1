package org.howard.edu.lsp.finalexam.question2;

/**
 * Creator of the Factory Method pattern. Subclasses decide which
 * {@link Document} to create; this class generates it and records it in the
 * shared {@link DocumentRegistry}.
 */
public abstract class DocumentGenerator {

    /**
     * Factory method implemented by subclasses.
     *
     * @return a new document
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document, then increments the shared count once.
     * If creation or generation throws, the count is not incremented.
     *
     * @return the generation message
     */
    public String generate() {
        Document document = createDocument();
        String result = document.generate();
        DocumentRegistry.getInstance().recordDocument();
        return result;
    }

    /**
     * Returns the application-wide document count (same for every generator).
     *
     * @return the shared count
     */
    public int getDocumentCount() {
        return DocumentRegistry.getInstance().getDocumentCount();
    }
}
