package com.reactblog.back.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "resume")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descript;
    private String workExp;
    private String myEdu;

    @Column(columnDefinition = "JSON")
    private String work;

    @Column(columnDefinition = "JSON")
    private String education;
}
