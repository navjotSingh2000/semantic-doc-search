package net.navjotsingh.semanticsearch.config;

import net.navjotsingh.semanticsearch.exceptions.DocumentNotFoundException;
import net.navjotsingh.semanticsearch.model.GlobalErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.multipart.MultipartException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DocumentNotFoundException.class)
    public ResponseEntity<GlobalErrorResponse> handleDocumentNotFoundException(
            DocumentNotFoundException ex, WebRequest request
    ) {
        GlobalErrorResponse errorResponse = new GlobalErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MultipartException.class)
    public ResponseEntity<GlobalErrorResponse> handleMultipartException(
            MultipartException ex, WebRequest request
    ) {
        GlobalErrorResponse errorResponse = new GlobalErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Request must be multipart/form-data"
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MissingServletRequestPartException.class)
    public ResponseEntity<GlobalErrorResponse> handleMissingServletRequestPartException(
            MissingServletRequestPartException ex, WebRequest request
    ) {
        GlobalErrorResponse errorResponse = new GlobalErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Required part '" + ex.getRequestPartName() + "' is missing"
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlobalErrorResponse> handleGlobalException(
            Exception ex, WebRequest request
    ) {
        GlobalErrorResponse errorResponse = new GlobalErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error"
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
