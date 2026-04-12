package com.museum.controller;

import com.museum.model.Artifact;
import com.museum.repository.ArtifactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

@Controller
public class ArtifactController {

    @Autowired
    private ArtifactRepository artifactRepository;

    @GetMapping("/")
    public String landingPage(Model model, HttpSession session) {
        boolean isAuthenticated = session.getAttribute("authenticated") != null && (boolean) session.getAttribute("authenticated");
        model.addAttribute("isAuthenticated", isAuthenticated);

        List<Artifact> artifacts = artifactRepository.findAll();

        // Extract unique categories and cities for filters
        java.util.Set<String> categories = artifacts.stream()
                .map(Artifact::getCategoryCode)
                .filter(java.util.Objects::nonNull)
                .collect(java.util.stream.Collectors.toSet());

        java.util.Set<String> cities = artifacts.stream()
                .map(Artifact::getCity)
                .filter(java.util.Objects::nonNull)
                .collect(java.util.stream.Collectors.toSet());

        System.out.println("DEBUG: Controller found " + artifacts.size() + " artifacts.");
        model.addAttribute("artifacts", artifacts);
        model.addAttribute("categories", categories);
        model.addAttribute("cities", cities);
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
