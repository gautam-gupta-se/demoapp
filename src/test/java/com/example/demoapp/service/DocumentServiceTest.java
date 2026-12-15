package com.example.demoapp.service;

import com.example.demoapp.dto.Document;
import com.example.demoapp.dto.DocumentDTO;
import com.example.demoapp.dto.DocumentProcessResponse;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentServiceTest {

    private final DocumentService documentService = new DocumentService();

    @Test
    void processesSupportedDocumentsUpToAndIncludingTheSizeLimit() {
        Document document = documentService.createDocument(new DocumentDTO("file.pdf", "PDF", 5_000, "user"));

        DocumentProcessResponse response = documentService.processDocumentById(document.getId());

        assertEquals("PROCESSED", response.getStatus());
        assertEquals("Document processed successfully", response.getMessage());
        assertEquals("PROCESSED", document.getStatus());
    }

    @Test
    void rejectsUnsupportedOrOversizedDocumentsAndDoesNotProcessTwice() {
        Document unsupported = documentService.createDocument(new DocumentDTO("file.doc", "DOC", 100, "user"));
        Document oversized = documentService.createDocument(new DocumentDTO("large.txt", "TXT", 5_001, "user"));
        Document valid = documentService.createDocument(new DocumentDTO("file.txt", "TXT", 1, "user"));

        assertEquals("UPLOADED", documentService.processDocumentById(unsupported.getId()).getStatus());
        assertEquals("UPLOADED", documentService.processDocumentById(oversized.getId()).getStatus());
        assertEquals("PROCESSED", documentService.processDocumentById(valid.getId()).getStatus());
        assertEquals("Document has already been processed",
                documentService.processDocumentById(valid.getId()).getMessage());
    }

    @Test
    void filtersByTypeAndStatusAndSortsByDescendingSize() {
        Document small = documentService.createDocument(new DocumentDTO("small.pdf", "PDF", 100, "user"));
        Document large = documentService.createDocument(new DocumentDTO("large.pdf", "PDF", 900, "user"));
        documentService.createDocument(new DocumentDTO("other.txt", "TXT", 500, "user"));
        documentService.processDocumentById(large.getId());

        List<Document> uploadedPdfs = documentService.getDocumentsByTypeAndStatus("pdf", "uploaded");
        List<Document> processedPdfs = documentService.getDocumentsByTypeAndStatus("PDF", "PROCESSED");

        assertEquals(List.of(small), uploadedPdfs);
        assertEquals(List.of(large), processedPdfs);
    }

    @Test
    void concurrentRequestsCannotProcessTheSameDocumentTwice() throws Exception {
        Document document = documentService.createDocument(new DocumentDTO("file.pdf", "PDF", 100, "user"));
        int requestCount = 16;
        CountDownLatch ready = new CountDownLatch(requestCount);
        CountDownLatch start = new CountDownLatch(1);
        ExecutorService executor = Executors.newFixedThreadPool(requestCount);
        try {
            List<Future<DocumentProcessResponse>> responses = new ArrayList<>();
            for (int i = 0; i < requestCount; i++) {
                responses.add(executor.submit(() -> {
                    ready.countDown();
                    start.await();
                    return documentService.processDocumentById(document.getId());
                }));
            }

            ready.await();
            start.countDown();
            long successfulProcesses = 0;
            for (Future<DocumentProcessResponse> response : responses) {
                if ("Document processed successfully".equals(response.get().getMessage())) {
                    successfulProcesses++;
                }
            }

            assertEquals(1, successfulProcesses);
            assertEquals("PROCESSED", document.getStatus());
        } finally {
            executor.shutdownNow();
        }
    }
}
