package com.museum.repository;

import com.museum.model.Artifact;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtifactRepository extends Neo4jRepository<Artifact, Long> {
    java.util.Optional<Artifact> findFirstByNameIgnoreCase(String name);
}
