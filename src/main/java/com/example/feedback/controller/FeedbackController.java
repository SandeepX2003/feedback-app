package com.example.feedback.controller;

import com.example.feedback.dto.CreateFeedbackRequest;
import com.example.feedback.model.Feedback;
import com.example.feedback.service.FeedbackService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Feedback> create(@Valid @RequestBody CreateFeedbackRequest request) {
        Feedback fb = new Feedback(request.getName(), request.getEmail(), request.getRating(), request.getComments());
        Feedback created = service.create(fb);
        return ResponseEntity.created(URI.create("/api/feedback/" + created.getId())).body(created);
    }

    @GetMapping
    public List<Feedback> listAll() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Feedback> update(@PathVariable Long id, @Valid @RequestBody CreateFeedbackRequest request) {
        Feedback toUpdate = new Feedback(request.getName(), request.getEmail(), request.getRating(), request.getComments());
        try {
            Feedback updated = service.update(id, toUpdate);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

