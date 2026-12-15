package com.example.demoapp.controller;

import com.example.demoapp.dto.Document;
import com.example.demoapp.dto.DocumentDTO;
import com.example.demoapp.dto.DocumentProcessResponse;
import com.example.demoapp.service.DocumentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping("/{id}")
    public Document getDocument(@PathVariable String id) {
        return documentService.getDocumentById(id);
    }

    @PostMapping
    public Document createDocument(@RequestBody DocumentDTO document) {
        return documentService.createDocument(document);
    }

    @GetMapping("/list")
    public List<Document> listDocuments() {
        return documentService.getAllDocument();
    }

    @PostMapping("/process/{id}")
    public DocumentProcessResponse processDocument(@PathVariable String id) {
        return documentService.processDocumentById(id);
    }

    @GetMapping("/filter")
    public List<Document> getDocumentsByTypeAndStatus(
            @RequestParam String type,
            @RequestParam String status
    ) {
        return documentService.getDocumentsByTypeAndStatus(type, status);
    }
    @GetMapping("/group/type")
    public Map<String,List<Document>> groupDocumentsByType() {
        return documentService.groupDocumentsByType();
    }
    @GetMapping("/group/status")
    public Map<String,List<Document>> groupDocumentsByStatus() {
        return documentService.groupDocumentsByStatus();
    }
}
