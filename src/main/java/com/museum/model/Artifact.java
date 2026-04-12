package com.museum.model;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import java.util.ArrayList;
import java.util.List;

@Node
public class Artifact {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String description;

    private String material;

    private String history;

    private String imageUrl;
    private String region;
    private String city;
    private String condition;
    private String actor;
    private String timeSpan;
    private String place;
    private String event;
    private String legalbody;
    private String rights;
    private Integer year;

    @Relationship(type = "HAS_KNOWLEDGE", direction = Relationship.Direction.OUTGOING)
    private List<KnowledgeTriple> knowledgeTriples = new ArrayList<>();

    // Constructors
    public Artifact() {
    }

    public Artifact(String name, String description, String material, String history, String imageUrl, String region,
            String city, Integer year) {
        this.name = name;
        this.description = description;
        this.material = material;
        this.history = history;
        this.imageUrl = imageUrl;
        this.region = region;
        this.city = city;
        this.year = year;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getHistory() {
        return history;
    }

    public void setHistory(String history) {
        this.history = history;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public String getActor() { return actor; }
    public void setActor(String actor) { this.actor = actor; }

    public String getTimeSpan() { return timeSpan; }
    public void setTimeSpan(String timeSpan) { this.timeSpan = timeSpan; }

    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }

    public String getEvent() { return event; }
    public void setEvent(String event) { this.event = event; }

    public String getLegalbody() { return legalbody; }
    public void setLegalbody(String legalbody) { this.legalbody = legalbody; }

    public String getRights() { return rights; }
    public void setRights(String rights) { this.rights = rights; }

    public List<KnowledgeTriple> getKnowledgeTriples() {
        return knowledgeTriples;
    }

    public void setKnowledgeTriples(List<KnowledgeTriple> knowledgeTriples) {
        this.knowledgeTriples = knowledgeTriples;
    }

    public String getCategoryCode() {
        String prefix = "A";
        if (material != null) {
            String m = material.toLowerCase();
            if (m.contains("bronze") || m.contains("copper") || m.contains("steel") ||
                    m.contains("wootz steel")
                    || m.contains("gold") || m.contains("silver") || m.contains("zinc alloy"))
                prefix = "Metal";
            else if (m.contains("steatite") || m.contains("sandstone") ||
                    m.contains("schist")
                    || m.contains("soapstone") || m.contains("basalt") || m.contains("marble")
                    || m.contains("chunar stone"))
                prefix = "Stone";
            else if (m.contains("palm leaf") || m.contains("cotton") ||
                    m.contains("silk") || m.contains("wool")
                    || m.contains("cotton") || m.contains("pigment") || m.contains("ivory") ||
                    m.contains("rosewood"))
                prefix = "Organic Materials";
            else if (m.contains("baked brick") || m.contains("jade") ||
                    m.contains("diamond") || m.contains("tempera"))
                prefix = "Ceramic & Minerals";
            else {
                prefix = "Other";
            }
        }
        return String.format("%s", prefix, id != null ? id : 0);
    }
}