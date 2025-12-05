package com.example.feedback.service;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FeedbackService {

    private final FeedbackRepository repo;

    public FeedbackService(FeedbackRepository repo) {
        this.repo = repo;
    }

    public Feedback create(Feedback feedback) {
        return repo.save(feedback);
    }

    public List<Feedback> listAll() {
        return repo.findAll();
    }

    public Optional<Feedback> findById(Long id) {
        return repo.findById(id);
    }

    public Feedback update(Long id, Feedback updated) {
        return repo.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setEmail(updated.getEmail());
            existing.setRating(updated.getRating());
            existing.setComments(updated.getComments());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Feedback not found: " + id));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

