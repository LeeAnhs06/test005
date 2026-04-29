package org.example.test005.service;


import org.example.test005.model.Spacecraft;
import org.springframework.data.domain.Page;

public interface SpacecraftService {
    Page<Spacecraft> getAll(int page);
    Spacecraft save(Spacecraft s);
    Spacecraft findById(Long id);
    void delete(Long id);
}