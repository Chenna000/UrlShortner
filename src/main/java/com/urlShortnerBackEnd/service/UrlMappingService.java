package com.urlShortnerBackEnd.service;

import com.urlShortnerBackEnd.dtos.ClickEventDTO;
import com.urlShortnerBackEnd.dtos.UrlMappindDTO;
import com.urlShortnerBackEnd.models.ClickEvent;
import com.urlShortnerBackEnd.models.UrlMapping;
import com.urlShortnerBackEnd.models.User;
import com.urlShortnerBackEnd.repository.ClickEventRepository;
import com.urlShortnerBackEnd.repository.UrlMappingRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

@Service    
@AllArgsConstructor
public class UrlMappingService {
    private UrlMappingRepository urlMappingRepository;
    private ClickEventRepository clickEventRepository;
    public UrlMappindDTO createShortUrl(String originalUrl, User user) {
    // Logic to create and return a shortened URL
      String shortUrl = generateShortUrl();
        UrlMapping urlMapping = new UrlMapping();
        urlMapping.setOriginalUrl(originalUrl);
        urlMapping.setShortenUrl(shortUrl);
        urlMapping.setUser(user);
        urlMapping.setCreated_date(LocalDateTime.now());
        UrlMapping savedUrlMapping = urlMappingRepository.save(urlMapping);
        return convertToDto(savedUrlMapping);
        // 3:03:00
    }
    private UrlMappindDTO convertToDto(UrlMapping urlMapping){
        UrlMappindDTO urlMappindDTO = new UrlMappindDTO();

        urlMappindDTO.setId(urlMapping.getId());
        urlMappindDTO.setOriginalUrl(urlMapping.getOriginalUrl());
        urlMappindDTO.setShortUrl(urlMapping.getShortenUrl());
        urlMappindDTO.setClickCount(urlMapping.getClick_count());
        urlMappindDTO.setCreatedAt(urlMapping.getCreated_date());
        urlMappindDTO.setUsername(urlMapping.getUser().getUsername());

        return urlMappindDTO;

    }
    private String generateShortUrl() {
    String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        StringBuilder shortUrl = new StringBuilder(8);
        for(int i=0;i<8;i++){
            shortUrl.append(characters.charAt(random.nextInt(characters.length())));
        }
        return shortUrl.toString();
    }
    public List<UrlMappindDTO> getUrlsByUser(User user) {
        List<UrlMapping> urlMappings = urlMappingRepository.findByUser(user);
        return urlMappings.stream().map(this::convertToDto).toList();
    }






    public List<ClickEventDTO> getClickEventByDate(String shortUrl, LocalDateTime start, LocalDateTime end) {
        UrlMapping urlMapping = urlMappingRepository.findByShortenUrl(shortUrl);
        if(urlMapping!=null){
            // find CLickEvents between Start and end dates
        return clickEventRepository.findByUrlMappingAndClickDateBetween(urlMapping,start,end)
                .stream().collect(Collectors.groupingBy(click->click.getClickDate().toLocalDate(),Collectors.counting()))
                .entrySet().stream().map(entry->{
                    ClickEventDTO clickEventDTO  = new ClickEventDTO();

                    clickEventDTO.setClickDate(entry.getKey());
                    clickEventDTO.setCount(entry.getValue());
                    return clickEventDTO;
                }).collect(Collectors.toList());
        }
        return null;
    }


    public Map<LocalDate, Long> getTotalClicksByUserAndDate(User user, LocalDate start, LocalDate end) {

        List<UrlMapping>urlMappings = urlMappingRepository.findByUser(user);
        List<ClickEvent>clickEvents=clickEventRepository.findByUrlMappingInAndClickDateBetween(urlMappings,start.atStartOfDay(),end.plusDays(1).atStartOfDay());

        return clickEvents.stream()
                .collect(Collectors.groupingBy(click->click.getClickDate().toLocalDate(),Collectors.counting()));

    }

    public UrlMapping getOriginalUrl(String shortUrl) {
        UrlMapping urlMapping= urlMappingRepository.findByShortenUrl(shortUrl);
        if(urlMapping!=null){
            // Increment Click Count
            urlMapping.setClick_count(urlMapping.getClick_count()+1);
            urlMappingRepository.save(urlMapping);

            // Record Click Event
            ClickEvent clickEvent = new ClickEvent();
            clickEvent.setClickDate(LocalDateTime.now());
            clickEvent.setUrlMapping(urlMapping);

            clickEventRepository.save(clickEvent);
        }
        return urlMapping;
    }
}
