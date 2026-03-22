package net.navjotsingh.semanticsearch.service.document;

import net.navjotsingh.semanticsearch.exceptions.DocumentException;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class DocumentService {
    private final DocumentParser documentParser;
    private final ChunkingService chunkingService;
    public DocumentService(DocumentParser documentParser, ChunkingService chunkingService) {
        this.documentParser = documentParser;
        this.chunkingService = chunkingService;
    }
    public boolean uploadDocument(MultipartFile multipartFile) {
        File file = convertToFile(multipartFile);
        try {
            List<Document> documents =  documentParser.parse(file);
            List<Document> chunks = chunkingService.createChunks(documents);

            System.out.println(Arrays.toString(chunks.toArray()));
            return true;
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
