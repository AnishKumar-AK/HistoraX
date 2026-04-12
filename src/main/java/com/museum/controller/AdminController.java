package com.museum.controller;

import com.museum.model.Artifact;
import com.museum.repository.ArtifactRepository;
import com.museum.service.ArtifactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private ArtifactRepository artifactRepository;

    @Autowired
    private ArtifactService artifactService;

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    private boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("authenticated") != null && (boolean) session.getAttribute("authenticated");
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (isAuthenticated(session)) {
            return "redirect:/admin";
        }
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        if (adminUsername.equals(username) && adminPassword.equals(password)) {
            session.setAttribute("authenticated", true);
            return "redirect:/admin";
        } else {
            return "redirect:/login?error";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/admin")
    public String adminPanel(Model model, HttpSession session) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }
        List<Artifact> artifacts = artifactRepository.findAll();
        model.addAttribute("artifacts", artifacts);
        return "admin";
    }

    @PostMapping("/admin/add")
    public String addArtifact(@ModelAttribute Artifact artifact, HttpSession session) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }
        artifactService.addArtifact(artifact);
        return "redirect:/admin";
    }

    @PostMapping("/admin/update")
    public String updateArtifact(@ModelAttribute Artifact artifact, HttpSession session) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }
        artifactService.updateArtifact(artifact);
        return "redirect:/admin";
    }

    @PostMapping("/admin/delete/{id}")
    public String deleteArtifact(@PathVariable("id") Long id, HttpSession session) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }
        artifactService.deleteArtifact(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/upload-csv")
    public ResponseEntity<?> uploadCSV(@RequestParam("file") MultipartFile file, HttpSession session) {
        if (!isAuthenticated(session)) {
            return ResponseEntity.status(401).build();
        }
        try {
            artifactService.importFromCSV(file.getInputStream());
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
