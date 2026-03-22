package net.navjotsingh.semanticsearch.controller;

import net.navjotsingh.semanticsearch.exceptions.DocumentNotFoundException;
import net.navjotsingh.semanticsearch.model.ResponseDocument;
import net.navjotsingh.semanticsearch.service.document.DocumentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value = "/api/v1/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }


    @PostMapping()
    public ResponseEntity<ResponseDocument> uploadDocuments( @RequestParam("file")MultipartFile file) {
        if(file.isEmpty()) {
            throw new DocumentNotFoundException("File not attached");
        }

        boolean success = documentService.uploadDocument(file);

        return new ResponseEntity<>(
                new ResponseDocument(201, "Document Uploaded"),
                HttpStatus.CREATED);
    }


}
