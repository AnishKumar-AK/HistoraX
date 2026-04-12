# HistoraX: AI-Powered Museum Graph Explorer 🏛️

HistoraX is a cutting-edge museum artifact visualization and exploration platform powered by **Spring Boot**, **Neo4j Graph Database**, and **Google Gemini AI**. Implemented with a Native GraphRAG architecture, HistoraX allows visitors to naturally converse with an embedded AI tour guide capable of traversing complex historical relations between artifacts.

## Features
- **GraphRAG Chatbot:** Conversational AI powered by Google Gemini that retrieves facts strictly from a locally hosted Neo4j graph database, preventing hallucination.
- **Dynamic Artifact Network:** Connects historical periods, materials, and creators accurately via Shared Nodes (Knowledge Triples).
- **Responsive Web UI:** Interactive galleries built with HTML/CSS and Thymeleaf backend integrations.

## Tech Stack
- **Backend:** Java 17, Spring Boot (Spring Web, Spring Data Neo4j)
- **Database:** Neo4j (Cypher Query Language)
- **AI/LLM:** Google Gemini API (`gemini-flash-latest` model)
- **Frontend:** Vanilla CSS, HTML5, Thymeleaf

## Getting Started

### Prerequisites
1. **Java 17+** installed.
2. **Neo4j Desktop** or Neo4j Aura running locally/remotely with APOC plugin enabled.
3. **Google Gemini API Key** from [Google AI Studio](https://aistudio.google.com/).

### Setup
1. Clone the repository
   ```bash
   git clone https://github.com/RashilYadav/HistoraX.git
   cd HistoraX
   ```
2. Configure your Database and AI API Key
   Open `src/main/resources/application.properties` and update the placeholders with your actual secrets:
   ```properties
   spring.neo4j.authentication.password=YOUR_NEO4J_PASSWORD
   gemini.api.key=YOUR_GEMINI_API_KEY
   ```
3. Load the Knowledge Graph in Neo4j Browser:
   Execute the Cypher loading script (included in documentation/data) to build the Artifact and Shared KnowledgeTriple nodes from your `YOUR_FILE.csv`.

### Run the Application
```bash
./mvnw spring-boot:run
```
Visit `http://localhost:8080` in your web browser.

## Contributing
Contributions, issues, and feature requests are welcome!

## License
This project is licensed under the MIT License.
