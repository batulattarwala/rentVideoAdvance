package com.example.RentVideoAdvance.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RentVideoAdvance.Entity.Video;

public interface VideoRepository extends JpaRepository<Video,Long>{
    List<Video> findByAvailableTrue();
}
