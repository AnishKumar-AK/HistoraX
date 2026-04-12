package com.museum.service;

import com.museum.model.Artifact;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ArtifactService {

    @Autowired
    private Neo4jClient neo4jClient;

    public void addArtifact(Artifact artifact) {
        saveOrUpdate(artifact, false);
    }

    public void updateArtifact(Artifact artifact) {
        saveOrUpdate(artifact, true);
    }

    private void saveOrUpdate(Artifact artifact, boolean isUpdate) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", artifact.getId());
        params.put("name", artifact.getName());
        params.put("description", artifact.getDescription());
        params.put("material", artifact.getMaterial());
        params.put("condition", artifact.getCondition());
        params.put("actor", artifact.getActor());
        params.put("timeSpan", artifact.getTimeSpan());
        params.put("place", artifact.getPlace());
        params.put("city", artifact.getCity());
        params.put("event", artifact.getEvent());
        params.put("legalbody", artifact.getLegalbody());
        params.put("rights", artifact.getRights());
        params.put("imageUrl", artifact.getImageUrl());

        List<Map<String, String>> props = Stream.of(
            Map.of("predicate", "MATERIAL", "object", artifact.getMaterial() != null ? artifact.getMaterial() : ""),
            Map.of("predicate", "CONDITION", "object", artifact.getCondition() != null ? artifact.getCondition() : ""),
            Map.of("predicate", "ACTOR", "object", artifact.getActor() != null ? artifact.getActor() : ""),
            Map.of("predicate", "DESCRIPTION", "object", artifact.getDescription() != null ? artifact.getDescription() : ""),
            Map.of("predicate", "TIME_SPAN", "object", artifact.getTimeSpan() != null ? artifact.getTimeSpan() : ""),
            Map.of("predicate", "PLACE", "object", artifact.getPlace() != null ? artifact.getPlace() : ""),
            Map.of("predicate", "CITY", "object", artifact.getCity() != null ? artifact.getCity() : ""),
            Map.of("predicate", "EVENT", "object", artifact.getEvent() != null ? artifact.getEvent() : ""),
            Map.of("predicate", "LEGAL_BODY", "object", artifact.getLegalbody() != null ? artifact.getLegalbody() : ""),
            Map.of("predicate", "RIGHTS", "object", artifact.getRights() != null ? artifact.getRights() : "")
        ).collect(Collectors.toList());

        params.put("props", props);

        String matchClause = isUpdate ? "MATCH (a:Artifact) WHERE id(a) = $id " : "MERGE (a:Artifact {name: $name}) ";
        
        String cypher = matchClause +
            "SET a.name = $name, " +
            "    a.description = $description, " +
            "    a.material = $material, " +
            "    a.condition = $condition, " +
            "    a.actor = $actor, " +
            "    a.timeSpan = $timeSpan, " +
            "    a.place = $place, " +
            "    a.city = $city, " +
            "    a.event = $event, " +
            "    a.legalbody = $legalbody, " +
            "    a.rights = $rights, " +
            "    a.imageUrl = $imageUrl " +
            "WITH a " +
            "UNWIND $props AS prop " +
            "WITH a, prop " +
            "WHERE prop.object IS NOT NULL AND trim(prop.object) <> '' " +
            "MERGE (k:KnowledgeTriple { " +
            "  predicate: prop.predicate, " +
            "  object: prop.object " +
            "}) " +
            "WITH a, k, prop " +
            "CALL apoc.merge.relationship(a, prop.predicate, {}, {}, k, {}) YIELD rel " +
            "RETURN count(rel)";

        neo4jClient.query(cypher).bindAll(params).run();
    }

    @Autowired
    private com.museum.repository.ArtifactRepository artifactRepository;

    @Transactional("transactionManager")
    public void deleteArtifact(Long id) {
        System.out.println("DEBUG: Deleting artifact with ID: " + id);
        
        try {
            // Step 1: Use repository for standard deletion (handles relationships)
            artifactRepository.deleteById(id);
            
            // Step 2: Clean up orphaned knowledge triples
            String cleanupCypher = "MATCH (k:KnowledgeTriple) WHERE NOT (k)<-[]-() DELETE k";
            neo4jClient.query(cleanupCypher).run();
            
            System.out.println("DEBUG: Deletion and cleanup executed for ID: " + id);
        } catch (Exception e) {
            System.err.println("ERROR: Deletion failed for ID: " + id);
            e.printStackTrace();
            throw new RuntimeException("Failed to delete artifact and clean orphans: " + e.getMessage(), e);
        }
    }

    @Transactional("transactionManager")
    public void importFromCSV(InputStream inputStream) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String headerLine = reader.readLine();
            if (headerLine == null) return;
            
            String[] headers = headerLine.split(",");
            Map<String, Integer> headerMap = new HashMap<>();
            for (int i = 0; i < headers.length; i++) {
                headerMap.put(headers[i].trim().toLowerCase(), i);
            }

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1); // Regex to handle commas in quotes
                
                Artifact artifact = new Artifact();
                artifact.setName(getValue(values, headerMap, "name"));
                artifact.setDescription(getValue(values, headerMap, "description"));
                artifact.setMaterial(getValue(values, headerMap, "material"));
                artifact.setCondition(getValue(values, headerMap, "condition"));
                artifact.setActor(getValue(values, headerMap, "actor"));
                artifact.setTimeSpan(getValue(values, headerMap, "timespan"));
                artifact.setPlace(getValue(values, headerMap, "place"));
                artifact.setCity(getValue(values, headerMap, "city"));
                artifact.setEvent(getValue(values, headerMap, "event"));
                artifact.setLegalbody(getValue(values, headerMap, "legalbody"));
                artifact.setRights(getValue(values, headerMap, "rights"));
                artifact.setImageUrl(getValue(values, headerMap, "imageurl"));

                if (artifact.getName() != null && !artifact.getName().isEmpty()) {
                    addArtifact(artifact);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to process CSV file", e);
        }
    }

    private String getValue(String[] values, Map<String, Integer> headerMap, String column) {
        Integer index = headerMap.get(column);
        if (index != null && index < values.length) {
            String val = values[index].trim();
            if (val.startsWith("\"") && val.endsWith("\"")) {
                val = val.substring(1, val.length() - 1);
            }
            return val;
        }
        return null;
    }
}
