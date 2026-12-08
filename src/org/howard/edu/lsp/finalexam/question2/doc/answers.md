# Question 2 - Answers

## Part C – Design Explanation and Justification

### Patterns used
**Factory Method.**
- `Document` is the product interface; `PdfDocument`, `WordDocument`, and `TextDocument` are concrete products, each returning its original message.
- `DocumentGenerator` is the abstract creator. It declares the factory method `createDocument()`, and `PdfDocumentGenerator`, `WordDocumentGenerator`, and `TextDocumentGenerator` override it to return the right product.
- The concrete generator chosen determines the document type, so the old `if/else` on a type string is gone.

**Singleton.**
- `DocumentRegistry` has a private constructor and a `private static final INSTANCE`, exposed only through `getInstance()`. Application code cannot create another registry.

### Justification
- *Factory Method* separates creating a document (subclasses) from using it (`DocumentGenerator.generate()`), and uses polymorphism instead of conditionals. New formats are added as new classes; no existing creator is modified.
- *Singleton* fixes the original bug: each `DocumentGenerator` created its own `DocumentRegistry`, so counts were per-generator (2 and 1). Now every generator calls `DocumentRegistry.getInstance()`, so all report the same count (3 and 3). An eagerly created instance is thread-safe, and `AtomicInteger` makes increments safe under concurrency.
- In `generate()`, the count is incremented only after `createDocument()` and `document.generate()` succeed, so a failure never increments it, and a success increments exactly once.

### How the patterns work together
`DocumentGenerator.generate()` is a template: the Factory Method hook produces the `Document`, then the method records it in the Singleton registry. The factory varies *what* is produced; the Singleton guarantees *one* shared place the production is counted, regardless of how many generator objects exist.

## Part D – Requirements Evolution (HTML and CSV)
1. **Add** `HtmlDocument.java` and `CsvDocument.java`, each implementing `Document` with `generate()` returning its message.
2. **Add** `HtmlDocumentGenerator.java` and `CsvDocumentGenerator.java`, each extending `DocumentGenerator` and overriding `createDocument()`.
3. **Add** tests for the new generators to `DocumentGeneratorTest`.

No changes are required to `Document`, `DocumentGenerator`, the existing creators, or `DocumentRegistry`. Because `generate()` in `DocumentGenerator` already uses `DocumentRegistry.getInstance()`, the new generators automatically share the same registry and count.
