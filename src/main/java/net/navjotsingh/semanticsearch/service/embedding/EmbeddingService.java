package net.navjotsingh.semanticsearch.service.embedding;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EmbeddingService {
    private final EmbeddingModel embeddingModel;

    public EmbeddingService(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    public EmbeddingResponse createEmbeddings(List<String> chunks) {
        EmbeddingResponse embeddingResponse = embeddingModel.embedForResponse(chunks);
        System.out.println(embeddingResponse);
        return embeddingResponse;
    }
}
