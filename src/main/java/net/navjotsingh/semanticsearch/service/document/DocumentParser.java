package net.navjotsingh.semanticsearch.service.document;

import net.navjotsingh.semanticsearch.exceptions.DocumentParserException;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class DocumentParser {

    private final Tika tika;

    public DocumentParser(Tika tika) {
        this.tika = tika;
    }

    public boolean parse(File file) {
        try {
            String text = tika.parseToString(file);
//            System.out.println(text.trim());
            System.out.println(text.trim().replace("\n", ""));
            return true;
        } catch (IOException | TikaException e) {
            throw new DocumentParserException("Error parsing the document", e);
        }
    }
}
