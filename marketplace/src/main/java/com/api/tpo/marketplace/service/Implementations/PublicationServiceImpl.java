package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.service.Interfaces.PublicationService;

@Service
public class PublicationServiceImpl implements PublicationService {

    @Autowired
    private PublicationRepository publicationRepository;

    @Override
    public Publication createPublication(Publication publication) {
        return publicationRepository.save(publication);
    }

    @Override
    public Publication getPublicationById(Long id) {
        return publicationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Publication> getAllPublications() {
        return publicationRepository.findAll();
    }

    @Override
    public Publication updatePublication(Long id, Publication publication) {
        if (publicationRepository.existsById(id)) {
            publication.setPublicationId(id);
            return publicationRepository.save(publication);
        }
        return null;
    }

    @Override
    public void deletePublication(Long id) {
        if (publicationRepository.existsById(id)) {
            publicationRepository.deleteById(id);
        }
    }
}
