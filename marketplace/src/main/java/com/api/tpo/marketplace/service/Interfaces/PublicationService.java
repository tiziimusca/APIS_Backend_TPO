package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Publication;

public interface PublicationService {
    Publication createPublication(Publication publication);

    Publication getPublicationById(Long id);

    List<Publication> getAllPublications();

    Publication updatePublication(Long id, Publication publication);
    
    void deletePublication(Long id);
}
