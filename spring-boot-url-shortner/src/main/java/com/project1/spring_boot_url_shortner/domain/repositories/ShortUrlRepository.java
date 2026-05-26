package com.project1.spring_boot_url_shortner.domain.repositories;

import com.project1.spring_boot_url_shortner.domain.entities.ShortUrl;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface ShortUrlRepository extends JpaRepository<ShortUrl,Long> {
    @Query("select su from ShortUrl su left join fetch su.createdBy where su.isPrivate = false order by su.createdAt desc")
    /* @EntityGraph(attributePaths = {"createdBy"}) */
    List<ShortUrl> findPublicShortUrls();
}
