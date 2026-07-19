package com.crio.starter.service;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.exchange.MemeDto;
import com.crio.starter.repository.MemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class MemeService {

    @Autowired
    private MemeRepository memeRepository;

    public String saveMeme(MemeDto dto) {
        // Handle 409 Conflict (Duplicate check)
        if (memeRepository.existsByNameAndUrlAndCaption(dto.getName(), dto.getUrl(), dto.getCaption())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Meme already exists");
        }

        // Map DTO to Entity
        MemeEntity entity = new MemeEntity();
        entity.setName(dto.getName());
        entity.setUrl(dto.getUrl());
        entity.setCaption(dto.getCaption());

        // Save and return the generated ID
        MemeEntity savedEntity = memeRepository.save(entity);
        return savedEntity.getId(); 
    }

    public List<MemeEntity> getLatestMemes() {
        return memeRepository.findTop100ByOrderByIdDesc();
    }

    public MemeEntity getMemeById(String id) {
        // Handle 404 Not Found
        return memeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Meme not found"));
    }
}
