
package com.example.rentvideo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Video {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String title;
private String director;
private String genre;
private boolean available=true;

}
