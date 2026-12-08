package org.howard.edu.lsp.finalexam.question2;

/** Concrete product: a PDF document. */
public class PdfDocument implements Document {
    /**
     * Generates the PDF document.
     *
     * @return the generation message
     */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}
