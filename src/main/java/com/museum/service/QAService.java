package com.museum.service;

import com.museum.model.KnowledgeTriple;
import com.museum.repository.KnowledgeTripleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QAService {

    @Autowired
    private KnowledgeTripleRepository repository;

    // Simple graph logic: Extract subject and predicate to find the object
    public String answerQuestion(String subject, String question) {
        String lowerQ = question.toLowerCase();
        
        // Determine the predicate based on the question
        String predicateMatch = "";
        if (lowerQ.contains("material") || lowerQ.contains("made of")) {
            predicateMatch = "material";
        } else if (lowerQ.contains("history") || lowerQ.contains("tell me about") || lowerQ.contains("when")) {
            predicateMatch = "history";
        } else if (lowerQ.contains("creator") || lowerQ.contains("who made") || lowerQ.contains("painter")) {
            predicateMatch = "creator";
        } else if (lowerQ.contains("description") || lowerQ.contains("what is")) {
            predicateMatch = "description";
        } else {
            return "I'm sorry, I don't know the answer to that question about " + subject + ". Try asking about its material, history, or creator.";
        }

        List<KnowledgeTriple> triples = repository.findBySubjectIgnoreCaseAndPredicateIgnoreCase(subject, predicateMatch);
        
        if (!triples.isEmpty()) {
            return triples.get(0).getObject();
        }

        return "I could not find information about the " + predicateMatch + " of " + subject + " in my knowledge graph.";
    }
}
