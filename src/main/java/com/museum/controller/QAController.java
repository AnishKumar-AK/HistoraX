package com.museum.controller;

import com.museum.model.Artifact;
import com.museum.repository.ArtifactRepository;
import com.museum.service.QAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/qa")
public class QAController {

    @Autowired
    private QAService qaService;

    @Autowired
    private ArtifactRepository artifactRepository;

    @GetMapping("/{id}")
    public String qaPage(@PathVariable("id") Long id, Model model) {
        Optional<Artifact> optionalArtifact = artifactRepository.findById(id);
        if (optionalArtifact.isPresent()) {
            model.addAttribute("artifact", optionalArtifact.get());
            return "qa";
        }
        return "redirect:/";
    }

    @PostMapping("/ask")
    @ResponseBody
    public String askQuestion(@RequestParam("subject") String subject, @RequestParam("question") String question) {
        return qaService.answerQuestion(subject, question);
    }
}
