package org.example.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Note {

    @Id
    private Long  id;
    private  String title;
    private  String content;
    private LocalDateTime created_at;

    //User_id need to be foreign key
    @ManyToOne
    private User user;
}

