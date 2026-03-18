# Data Management Guide: Artifacts & Q&A

This guide explains how to manage your museum's artifact data and customize the Q&A system's keyword matching.

---

## 1. Adding or Updating Artifacts

Your project uses a `DataSeeder` to populate the database during development.

### Using DataSeeder
To add a new artifact or update existing ones, modify the file:
`src/main/java/com/museum/config/DataSeeder.java`

1.  **Define the Artifact:** Create a new `Artifact` object.
    ```java
    Artifact myArtifact = new Artifact(
        "Name", 
        "Description", 
        "Material", 
        "History", 
        "Image URL"
    );
    ```
2.  **Save the Artifact:** Add it to the `artifactRepo.saveAll()` list.
3.  **Wipe & Re-seed (Optional):** If you want to force updates on existing data, the `DataSeeder` currently checks `if (artifactRepo.count() == 0)`. To re-seed, you can either clear your database manually or temporarily comment out that check.

### Understanding the Data Models
*   **Artifact (`src/main/java/com/museum/model/Artifact.java`):** Stores the basic details (Name, Material, History, Description, Image).
*   **KnowledgeTriple (`src/main/java/com/museum/model/KnowledgeTriple.java`):** Stores specific "triples" (Subject, Predicate, Object) used specifically for the Q&A logic.

---

## 2. Managing Q&A Data (Triples)

The Q&A system uses "Knowledge Triples" to retrieve specific answers. 

### Adding Knowledge for Q&A
In `DataSeeder.java`, find the seeding section for triples. A triple links an artifact to a specific category:

```java
// Template: new KnowledgeTriple("Artifact Name", "predicate", "The Answer Content")
tripleRepo.save(new KnowledgeTriple("Mona Lisa", "material", "Oil on Poplar Panel"));
```

**Common Predicates (Categories):**
*   `material`: What it's made of.
*   `history`: Its origin or timeline.
*   `creator`: Who made/painted it.
*   `description`: General facts.

---

## 3. Changing Q&A Keywords

The Q&A system matches user questions to the "Predicate" (category) using keywords.

### Modifying Keywords
Open the file:
`src/main/java/com/museum/service/QAService.java`

Inside the `answerQuestion` method, you will see a series of `if/else` statements that check `lowerQ.contains(...)`.

**To add a new keyword (e.g., matching "origin" to "history"):**
Find this block:
```java
} else if (lowerQ.contains("history") || lowerQ.contains("tell me about") || lowerQ.contains("when")) {
    predicateMatch = "history";
}
```
And change it to:
```java
} else if (lowerQ.contains("history") || lowerQ.contains("tell me about") || lowerQ.contains("when") || lowerQ.contains("origin")) {
    predicateMatch = "history";
}
```

**To add a completely new category:**
1.  Add a new `else if` block in `QAService.java`.
2.  Assign a new `predicateMatch` (e.g., `predicateMatch = "price";`).
3.  Ensure you have added a corresponding `KnowledgeTriple` in `DataSeeder.java` with that predicate name (e.g., `new KnowledgeTriple("Artifact", "price", "$1,000,000")`).

---

## Summary of Files
*   **Data Entry:** [DataSeeder.java](file:///d:/javaProjectSem2/src/main/java/com/museum/config/DataSeeder.java)
*   **Keyword Logic:** [QAService.java](file:///d:/javaProjectSem2/src/main/java/com/museum/service/QAService.java)
