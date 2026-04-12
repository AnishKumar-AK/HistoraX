package com.museum.repository;

import com.museum.model.KnowledgeTriple;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnowledgeTripleRepository extends Neo4jRepository<KnowledgeTriple, Long> {
    @org.springframework.data.neo4j.repository.query.Query("MATCH (a:Artifact)-[]->(k:KnowledgeTriple) WHERE toLower(a.name) = toLower($subject) AND toLower(k.predicate) = toLower($predicate) RETURN k")
    List<KnowledgeTriple> findBySubjectIgnoreCaseAndPredicateIgnoreCase(String subject, String predicate);
    
    @org.springframework.data.neo4j.repository.query.Query("MATCH (a:Artifact)-[]->(k:KnowledgeTriple) WHERE toLower(a.name) = toLower($subject) RETURN k")
    List<KnowledgeTriple> findBySubjectIgnoreCase(String subject);
}
