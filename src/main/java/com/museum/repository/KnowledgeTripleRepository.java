package com.museum.repository;

import com.museum.model.KnowledgeTriple;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnowledgeTripleRepository extends JpaRepository<KnowledgeTriple, Long> {
    List<KnowledgeTriple> findBySubjectIgnoreCaseAndPredicateIgnoreCase(String subject, String predicate);
    List<KnowledgeTriple> findBySubjectIgnoreCase(String subject);
}
