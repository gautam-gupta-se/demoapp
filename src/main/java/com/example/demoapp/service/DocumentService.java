package com.example.demoapp.service;

import com.example.demoapp.dto.Document;
import com.example.demoapp.dto.DocumentDTO;
import com.example.demoapp.dto.DocumentProcessResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

@Service
public class DocumentService {

    private static final int MAX_SIZE_IN_KB = 5_000;
    private final ConcurrentMap<String, Document> documentDB = new ConcurrentHashMap<>();

    public Document getDocumentById(String id){
        return documentDB.get(id);
    }

    public Document createDocument(DocumentDTO document){
        String id = UUID.randomUUID().toString();
        Document newDocument = new Document(
                id,
                document.getName(),
                document.getType(),
                document.getSizeInKB(),
                document.getUploadedBy(),
                "UPLOADED"
        );

        documentDB.put(id, newDocument);
        return newDocument;
    }

    public List<Document> getAllDocument(){
        return List.copyOf(documentDB.values());
    }

    public List<Document> getDocumentsByTypeAndStatus(String type, String status) {
        return documentDB.values().stream()
                .filter(document -> type.equalsIgnoreCase(document.getType()))
                .filter(document -> status.equalsIgnoreCase(document.getStatus()))
                .sorted((first, second) -> Integer.compare(second.getSizeInKB(), first.getSizeInKB()))
                .collect(Collectors.toList());
    }
    //groupingBy--> type
    public Map<String,List<Document>> groupDocumentsByType() {
        return documentDB.values().stream()
                .collect(Collectors.groupingBy(Document::getType));
    }
    //groupingBy--> statuses
    public Map<String,List<Document>> groupDocumentsByStatus() {
        return documentDB.values().stream()
                .collect(Collectors.groupingBy(Document::getStatus));
    }

    public DocumentProcessResponse processDocumentById(String id) {
        Document document = documentDB.get(id);
        if (document == null) {
            return new DocumentProcessResponse(null, "PENDING", "Document not found");
        }

        synchronized (document) {
            if ("PROCESSED".equalsIgnoreCase(document.getStatus())) {
                return new DocumentProcessResponse(id, "PROCESSED", "Document has already been processed");
            }
            if (!checkEligibility(document)) {
                return new DocumentProcessResponse(
                        id,
                        document.getStatus(),
                        "Only PDF or TXT documents of 5,000 KB or less can be processed"
                );
            }

            document.setStatus("PROCESSED");
            return new DocumentProcessResponse(id, "PROCESSED", "Document processed successfully");
        }
    }

    public boolean checkEligibility(Document document){
        return document.getType() != null
                && (document.getType().equalsIgnoreCase("PDF") || document.getType().equalsIgnoreCase("TXT"))
                && document.getSizeInKB() >= 0
                && document.getSizeInKB() <= MAX_SIZE_IN_KB;
    }
}

/*
Implement an API to process an uploaded document.
 Only documents of type PDF or TXT and with a size of 5,000 KB or less can be processed.
  A document that is already processed cannot be processed again.
*/
/*{
        "documentId": 1,
        "status": "PROCESSED",
        "message": "Document processed successfully"
        }*/

//groupingBy-->
//concurrent--> duplicate processing

/*
Implement an API to retrieve documents based on document type and processing status. Sort the matching documents by size in descending order.

Suppose two requests arrive simultaneously to process the same document. Modify your implementation so that the document cannot be processed twice.

*/
