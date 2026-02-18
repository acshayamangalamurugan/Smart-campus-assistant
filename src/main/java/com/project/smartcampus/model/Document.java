package com.project.smartcampus.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Document {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private LocalDateTime uploadedAt;

    @OneToMany(mappedBy="document", cascade=CascadeType.ALL, orphanRemoval=true, fetch=fetchType.LAZY)
    private List<DocumentChunk> chunks;

}
