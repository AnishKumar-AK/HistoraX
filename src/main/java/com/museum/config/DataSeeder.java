package com.museum.config;

import com.museum.model.Artifact;
import com.museum.model.KnowledgeTriple;
import com.museum.repository.ArtifactRepository;
import com.museum.repository.KnowledgeTripleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataSeeder {
        @Bean
        public CommandLineRunner seedData(ArtifactRepository artifactRepo, KnowledgeTripleRepository tripleRepo) {
                return args -> {
                        artifactRepo.deleteAll();
                        tripleRepo.deleteAll();

                        // Artifact 1
                        Artifact monaLisa = new Artifact("Mona Lisa",
                                        "A half-length portrait painting by the Italian artist Leonardo da Vinci.",
                                        "Oil on Poplar Panel",
                                        "Painted between 1503 and 1506.",
                                        "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ec/Mona_Lisa%2C_by_Leonardo_da_Vinci%2C_from_C2RMF_retouched.jpg/402px-Mona_Lisa%2C_by_Leonardo_da_Vinci%2C_from_C2RMF_retouched.jpg",
                                        "Europe", 1503);

                        // Artifact 2
                        Artifact rosettaStone = new Artifact("Rosetta Stone",
                                        "A granodiorite stele inscribed with three versions of a decree.",
                                        "Granodiorite",
                                        "Created in 196 BC.",
                                        "/images/Rosetta_Stone.JPG",
                                        "Africa", -196);

                        // Artifact 3
                        Artifact theThinker = new Artifact("The Thinker",
                                        "A bronze sculpture by Auguste Rodin.",
                                        "Bronze",
                                        "Conceived in 1880, cast in 1904.",
                                        "/images/stoneSculpture.jpg",
                                        "Europe", 1880);

                        // New Artifacts
                        Artifact tutankhamun = new Artifact("King Tut's Mask",
                                        "The funerary mask of the 18th-dynasty pharaoh Tutankhamun.",
                                        "Gold", "Discovered in 1922.", "/images/tutankhamun_mask.png", "Africa", -1323);
                        Artifact greatWave = new Artifact("The Great Wave",
                                        "Under the Wave off Kanagawa woodblock print.",
                                        "Paper", "Circa 1831.", "/images/great_wave.png", "Asia", 1831);
                        Artifact venus = new Artifact("Venus de Milo",
                                        "An ancient Greek statue and one of the most famous works of ancient Greek sculpture.",
                                        "Stone", "Created between 150 and 125 BC.", "/images/venus_de_milo.png",
                                        "Europe", -130);
                        Artifact warrior = new Artifact("Terracotta Warrior",
                                        "Life-sized funerary art buried with the first Emperor of China.",
                                        "Stone", "Late 3rd century BC.", "/images/terracotta_warrior.png", "Asia",
                                        -210);
                        Artifact libertyBell = new Artifact("Liberty Bell",
                                        "An iconic symbol of American independence.",
                                        "Metal", "Cast in 1752.", "/images/liberty_bell.png", "North America", 1752);
                        Artifact pearlEarring = new Artifact("Girl with a Pearl Earring",
                                        "An oil painting by Dutch Golden Age painter Johannes Vermeer.",
                                        "Oil", "Circa 1665.", "/images/pearl_earring.png", "Europe", 1665);
                        Artifact sunStone = new Artifact("Aztec Sun Stone",
                                        "A late post-classic Mexica sculpture.",
                                        "Stone", "Early 16th century.", "/images/aztec_sun_stone.png", "North America",
                                        1510);
                        Artifact vikingSword = new Artifact("Viking Sword",
                                        "A high-quality Ulfberht type sword.",
                                        "Metal", "9th-11th century.", "/images/viking_sword.png", "Europe", 900);
                        Artifact nefertiti = new Artifact("Bust of Nefertiti",
                                        "A painted limestone bust of the Great Royal Wife of Akhenaten.",
                                        "Stone", "1345 BC.", "/images/bust_nefertiti.png", "Africa", -1345);
                        Artifact starryNight = new Artifact("The Starry Night",
                                        "Van Gogh's masterpiece painted while at the Saint-Paul-de-Mausole asylum.",
                                        "Oil", "Painted in 1889.", "/images/starry_night.png", "Europe", 1889);

                        artifactRepo.saveAll(Arrays.asList(
                                        monaLisa, rosettaStone, theThinker,
                                        tutankhamun, greatWave, venus, warrior,
                                        libertyBell, pearlEarring, sunStone,
                                        vikingSword, nefertiti, starryNight));

                        // Seed Knowledge Triples for Mona Lisa
                        tripleRepo.save(new KnowledgeTriple("Mona Lisa", "material", "Oil on Poplar Panel"));
                        tripleRepo.save(
                                        new KnowledgeTriple("Mona Lisa", "history",
                                                        "Painted between 1503 and 1506 by Leonardo da Vinci."));
                        tripleRepo.save(new KnowledgeTriple("Mona Lisa", "creator", "Leonardo da Vinci"));
                        tripleRepo.save(new KnowledgeTriple("Mona Lisa", "description",
                                        "A renowned half-length portrait."));

                        // Seed Knowledge Triples for Rosetta Stone
                        tripleRepo.save(new KnowledgeTriple("Rosetta Stone", "material", "Granodiorite"));
                        tripleRepo.save(new KnowledgeTriple("Rosetta Stone", "history",
                                        "Created in 196 BC, discovered in 1799."));
                        tripleRepo.save(new KnowledgeTriple("Rosetta Stone", "creator", "Ptolemaic Kingdom"));
                        tripleRepo.save(new KnowledgeTriple("Rosetta Stone", "description",
                                        "A stele with texts in Ancient Egyptian hieroglyphs, Demotic script, and Ancient Greek."));

                        // Seed Knowledge Triples for The Thinker
                        tripleRepo.save(new KnowledgeTriple("The Thinker", "material", "Bronze"));
                        tripleRepo.save(new KnowledgeTriple("The Thinker", "history",
                                        "Conceived in 1880 as part of The Gates of Hell, first large bronze cast in 1904."));
                        tripleRepo.save(new KnowledgeTriple("The Thinker", "creator", "Auguste Rodin"));
                        tripleRepo.save(new KnowledgeTriple("The Thinker", "description",
                                        "A naked male figure sitting on a rock with his chin resting on one hand."));
                        System.out.println("DATA SEEDER COMPLETE. ARTIFACTS IN DB: " + artifactRepo.count());
                };
        }
}
