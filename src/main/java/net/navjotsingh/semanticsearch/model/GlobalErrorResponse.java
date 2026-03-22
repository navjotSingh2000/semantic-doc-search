package net.navjotsingh.semanticsearch.model;

public record GlobalErrorResponse(
        int status,
        String message
        ) {
}
