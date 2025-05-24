package com.example.RentVideoAdvance.Controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import com.example.RentVideoAdvance.Repository.VideoRepository;
import com.example.RentVideoAdvance.Entity.Video;
@RestController
@RequestMapping("/api/videos")
public class VideoController {
    @Autowired private VideoRepository videoRepo;

    @GetMapping
    public List<Video> getAllAvailableVideos() {
        return videoRepo.findByAvailableTrue();
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public Video addVideo(@RequestBody Video video) {
        return videoRepo.save(video);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Video updateVideo(@PathVariable Long id, @RequestBody Video updated) {
        Video video = videoRepo.findById(id).orElseThrow();
        video.setTitle(updated.getTitle());
        video.setGenre(updated.getGenre());
        video.setDirector(updated.getDirector());
        return videoRepo.save(video);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public void deleteVideo(@PathVariable Long id) {
        videoRepo.deleteById(id);
    }
}
