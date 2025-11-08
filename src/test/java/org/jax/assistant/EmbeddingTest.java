package org.jax.assistant;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.*;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.FileSystems;
import java.nio.file.PathMatcher;
import java.util.List;

@SpringBootTest
public class EmbeddingTest {

    @Resource
    private EmbeddingStore<TextSegment> codingEmbeddingStore;

    @Resource
    private EmbeddingStore<TextSegment> medicalEmbeddingStore;

    @Autowired
    private EmbeddingModel embeddingModel;
    @Test
    void testEmbedding() {
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.md");
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("src/main/resources/doc/coding", pathMatcher, new TextDocumentParser());

//        Document document = FileSystemDocumentLoader.loadDocument("src/main/resources/doc/medical/神经内科.md");
//        List<Document> documents = List.of(document);

        EmbeddingStoreIngestor
                .builder()
                .embeddingStore(codingEmbeddingStore)
                .embeddingModel(embeddingModel)
                .build()
                .ingest(documents);
    }

    @Test
    void testEmbeddingUpload() {
        // 1. Load documents
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.md");
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("src/main/resources/doc/coding", pathMatcher, new TextDocumentParser());

        // 2. Split documents
        DocumentByParagraphSplitter paragraphSplitter = new DocumentByParagraphSplitter(1000, 200);

        // 3. Customize Ingestor
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(paragraphSplitter)
                .textSegmentTransformer(textSegment -> TextSegment.from(
                        textSegment.metadata().getString("file_name") + "\n" + textSegment.text(),
                        textSegment.metadata()
                ))
                .embeddingModel(embeddingModel)
                .embeddingStore(codingEmbeddingStore)
                .build();
        ingestor.ingest(documents);
    }

    @Test
    void testEmbeddingSearch() {
        EmbeddingSearchResult<TextSegment> result = medicalEmbeddingStore.search(
                EmbeddingSearchRequest.builder()
                        .queryEmbedding(embeddingModel.embed("介绍一下专家团队").content())
                        .maxResults(5)
                        .build()
        );

        List<EmbeddingMatch<TextSegment>> matches = result.matches();
        for (EmbeddingMatch<TextSegment> match : matches) {
            IO.println(match.score());
            IO.println(match.embedded().text());
        }

    }
}
