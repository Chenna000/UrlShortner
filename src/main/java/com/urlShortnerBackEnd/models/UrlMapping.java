package com.urlShortnerBackEnd.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String originalUrl;

    private String shortenUrl;
    private int click_count = 0;

    private LocalDateTime created_date;


    // Mapping Between User and Url Mapping Enities
    // 1 User -> Can Have multiple Urls(M)
    // Relation is 1 (User):Many(UrlMapping)
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    // Many ClickEvents Belongs to One UrlMapping
    // So Many to One Relations From ClickEvent Side
    // One to Many Relation From Url Mapping

    @OneToMany(mappedBy = "urlMapping")
    private List<ClickEvent>clickEvents;


}
