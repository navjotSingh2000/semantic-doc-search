package net.navjotsingh.semanticsearch.service.document;

import net.navjotsingh.semanticsearch.exceptions.DocumentException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class DocumentService {
    private final DocumentParser documentParser;
    public DocumentService(DocumentParser documentParser) {
        this.documentParser = documentParser;
    }
    public boolean uploadDocument(MultipartFile multipartFile) {
        File file = convertToFile(multipartFile);
        try {
            return documentParser.parse(file);
        } finally {
            deleteTempFile(file);
        }
    }

    public File convertToFile(MultipartFile multipartFile) {
        try {
            String prefix = "upload-";
            String suffix = multipartFile
                    .getOriginalFilename() != null
                    ? "-" + multipartFile.getOriginalFilename()
                    : ".tmp";
            // it's going to system's default temp folder
            Path tempFile = Files.createTempFile(prefix, suffix);
            multipartFile.transferTo(tempFile);

            return tempFile.toFile();
        } catch (IOException e) {
            throw new DocumentException("Failed to convert uploaded file", e);
        }
    }

    public void deleteTempFile(File file) {
        try {
            Files.deleteIfExists(file.toPath());
        } catch (IOException e) {
            throw new DocumentException("Failed to delete uploaded file", e);
        }
    }
}
