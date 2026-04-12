package com.museum.service;

import com.museum.model.KnowledgeTriple;
import com.museum.repository.ArtifactRepository;
import com.museum.repository.KnowledgeTripleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QAService {

    @Autowired
    private KnowledgeTripleRepository repository;

    @Autowired
    private ArtifactRepository artifactRepository;

    @Autowired
    private GeminiService geminiService;

    // GraphRAG: Extract rich context from Neo4j and use Gemini AI for
    // conversational answers
    public String answerQuestion(String subject, String question) {
        StringBuilder contextBuilder = new StringBuilder();

        // 1. Base Node Data
        java.util.Optional<com.museum.model.Artifact> artifactOpt = artifactRepository
                .findFirstByNameIgnoreCase(subject);
        if (artifactOpt.isPresent()) {
            com.museum.model.Artifact a = artifactOpt.get();
            contextBuilder.append("Artifact Name: ").append(a.getName()).append("\n");
            if (a.getDescription() != null)
                contextBuilder.append("Description: ").append(a.getDescription()).append("\n");
            if (a.getMaterial() != null)
                contextBuilder.append("Material: ").append(a.getMaterial()).append("\n");
            if (a.getHistory() != null)
                contextBuilder.append("History: ").append(a.getHistory()).append("\n");
        } else {
            return "I could not find the artifact '" + subject + "' in my Knowledge Graph.";
        }

        // 2. Fetch all KnowledgeTriples connected to this Artifact from Graph Database
        List<KnowledgeTriple> triples = repository.findBySubjectIgnoreCase(subject);
        for (KnowledgeTriple t : triples) {
            contextBuilder.append(t.getPredicate()).append(": ").append(t.getObject()).append("\n");
        }

        String graphContext = contextBuilder.toString();

        // 3. Generate Natural Answer using Gemini API
        return geminiService.getAnswer(graphContext, question);
    }
}