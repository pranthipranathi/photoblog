package com.pranathi.photoblg.controller;

import com.pranathi.photoblg.model.Photo;
import com.pranathi.photoblg.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/photos")
@CrossOrigin(origins = "*")
public class PhotoController {

    @Autowired
    private PhotoService photoService;

    @PostMapping
    public Photo uploadPhoto(@RequestBody Photo photo) {
        return photoService.uploadPhoto(photo);
    }

    @GetMapping
    public List<Photo> getAllPhotos() {
        return photoService.getAllPhotos();
    }

    @GetMapping("/category/{category}")
    public List<Photo> getByCategory(
            @PathVariable String category) {
        return photoService.getPhotosByCategory(category);
    }

    @GetMapping("/{id}")
    public Photo getPhotoById(@PathVariable Long id) {
        return photoService.getPhotoById(id);
    }

    @PutMapping("/{id}/like")
    public Photo likePhoto(@PathVariable Long id) {
        return photoService.likePhoto(id);
    }

    @DeleteMapping("/{id}")
    public String deletePhoto(@PathVariable Long id) {
        photoService.deletePhoto(id);
        return "Photo deleted successfully!";
    }
}