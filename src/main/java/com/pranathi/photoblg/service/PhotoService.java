package com.pranathi.photoblg.service;

import com.pranathi.photoblg.model.Photo;
import com.pranathi.photoblg.repository.PhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PhotoService {

    @Autowired
    private PhotoRepository photoRepository;

    public Photo uploadPhoto(Photo photo) {
        photo.setCreatedAt(LocalDateTime.now());
        photo.setLikeCount(0);
        photo.setViewCount(0);
        return photoRepository.save(photo);
    }

    public List<Photo> getAllPhotos() {
        return photoRepository.findAll();
    }

    public List<Photo> getPhotosByCategory(String category) {
        return photoRepository.findByCategory(category);
    }

    public Photo getPhotoById(Long id) {
        Photo photo = photoRepository.findById(id).orElseThrow();
        photo.setViewCount(photo.getViewCount() + 1);
        return photoRepository.save(photo);
    }

    public Photo likePhoto(Long id) {
        Photo photo = photoRepository.findById(id).orElseThrow();
        photo.setLikeCount(photo.getLikeCount() + 1);
        return photoRepository.save(photo);
    }

    public void deletePhoto(Long id) {
        photoRepository.deleteById(id);
    }
}