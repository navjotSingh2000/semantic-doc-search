package net.navjotsingh.semanticsearch.service.document;

import net.navjotsingh.semanticsearch.exceptions.DocumentParserException;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class DocumentParser {

    private final Tika tika;

    public DocumentParser(Tika tika) {
        this.tika = tika;
    }

    public List<Document> parse(File file) {
        Resource resource = new FileSystemResource(file);
        TikaDocumentReader document = new TikaDocumentReader(resource);
        return document.get();
    }
}
