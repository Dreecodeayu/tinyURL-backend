package com.tinyURL.tinyURL.repository;

import com.tinyURL.tinyURL.entity.tinyURLEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface tinyURLrepository extends JpaRepository<tinyURLEntity, Long>{
    Optional<tinyURLEntity> findByShortCode(String shortCode);

}
