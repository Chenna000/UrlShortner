package com.urlShortnerBackEnd.repository;

import com.urlShortnerBackEnd.models.ClickEvent;
import com.urlShortnerBackEnd.models.UrlMapping;
import com.urlShortnerBackEnd.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {

    List<ClickEvent>findByUrlMappingAndClickDateBetween(UrlMapping urlMapping, LocalDateTime startDate,LocalDateTime endDate);

    List<ClickEvent> findByUrlMappingInAndClickDateBetween(List<UrlMapping> urlMappings, LocalDateTime localDateTime, LocalDateTime localDateTime1);
}
