package net.navjotsingh.semanticsearch.controller;

import net.navjotsingh.semanticsearch.exceptions.DocumentException;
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
        if(file.isEmpty()) throw new DocumentException("File not attached");
        documentService.uploadDocument(file);
        ResponseDocument response = new ResponseDocument(201, "Document Uploaded");
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
}
