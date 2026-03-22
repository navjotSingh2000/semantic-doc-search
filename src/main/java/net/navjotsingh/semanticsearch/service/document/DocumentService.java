package net.navjotsingh.semanticsearch.service.document;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentService {
    public boolean uploadDocument(MultipartFile file) {
        return true;
    }
}
