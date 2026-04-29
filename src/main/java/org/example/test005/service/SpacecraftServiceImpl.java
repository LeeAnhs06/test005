package org.example.test005.service;


import org.example.test005.model.Spacecraft;
import org.example.test005.repository.SpacecraftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class SpacecraftServiceImpl implements SpacecraftService {

    @Autowired
    private SpacecraftRepository repo;

    @Override
    public Page<Spacecraft> getAll(int page) {
        Pageable pageable = PageRequest.of(page, 5);
        return repo.findAll(pageable);
    }

    @Override
    public Spacecraft save(Spacecraft s) {
        return repo.save(s);
    }

    @Override
    public Spacecraft findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}