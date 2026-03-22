package net.navjotsingh.semanticsearch.exceptions;

import org.springframework.web.multipart.MultipartException;

public class DocumentNotFoundException extends RuntimeException {
    public DocumentNotFoundException(String message) {
        super(message);
    }
}
