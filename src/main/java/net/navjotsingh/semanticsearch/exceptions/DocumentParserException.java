package net.navjotsingh.semanticsearch.exceptions;

public class DocumentParserException extends RuntimeException {
    public DocumentParserException(String message) {
        super(message);
    }

    public DocumentParserException(String message, Throwable cause) {
        super(message, cause);
    }
}
