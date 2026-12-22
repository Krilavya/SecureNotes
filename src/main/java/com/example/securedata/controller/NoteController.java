package com.example.securedata.controller;

import com.example.securedata.entity.Note;
import com.example.securedata.repository.AppUserRepository;
import com.example.securedata.repository.NoteRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class NoteController {
    private final AppUserRepository users;
    private final NoteRepository notes;
    public NoteController(AppUserRepository users, NoteRepository notes) { this.users = users; this.notes = notes; }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        var user = users.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("notes", notes.findAllByOwnerIdOrderByCreatedAtDesc(user.getId()));
        model.addAttribute("noteForm", new NoteForm());
        return "dashboard";
    }

    @PostMapping("/notes")
    public String createNote(@Valid @ModelAttribute("noteForm") NoteForm form, BindingResult result, Authentication auth, Model model) {
        if (result.hasErrors()) return dashboard(auth, model);
        var user = users.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        notes.save(new Note(form.getTitle().trim(), form.getContent().trim(), user));
        return "redirect:/dashboard?created";
    }

    @PostMapping("/notes/{id}/delete")
    public String deleteNote(@PathVariable Long id, Authentication auth) {
        var user = users.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        notes.findByIdAndOwnerId(id, user.getId()).ifPresent(notes::delete);
        return "redirect:/dashboard?deleted";
    }

    public static class NoteForm {
        @NotBlank @Size(max=120) private String title;
        @NotBlank @Size(max=3000) private String content;
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }
}
