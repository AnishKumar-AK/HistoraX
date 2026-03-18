package com.museum.controller;

import com.museum.model.Artifact;
import com.museum.repository.ArtifactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Controller
public class ArtifactController {

    @Autowired
    private ArtifactRepository artifactRepository;

    @GetMapping("/")
    public String landingPage(Model model) {
        List<Artifact> artifacts = artifactRepository.findAll();
        System.out.println("DEBUG: Controller found " + artifacts.size() + " artifacts.");
        model.addAttribute("artifacts", artifacts);
        return "index";
    }

    @GetMapping("/artifact/{id}")
    public String detailsPage(@PathVariable("id") Long id, Model model) {
        Optional<Artifact> optionalArtifact = artifactRepository.findById(id);
        if (optionalArtifact.isPresent()) {
            model.addAttribute("artifact", optionalArtifact.get());
            return "details";
        }
        return "redirect:/";
    }
}
