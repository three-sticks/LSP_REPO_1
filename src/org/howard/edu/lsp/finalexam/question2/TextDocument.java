package org.howard.edu.lsp.finalexam.question2;

/** Concrete product: a Text document. */
public class TextDocument implements Document {
    /**
     * Generates the Text document.
     *
     * @return the generation message
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}
