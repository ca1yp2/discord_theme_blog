package com.reactblog.back.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "about")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class About {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descript;
    private String aboutTitle;
    private String aboutContent;
    private String name;
    private String phone;
    private String age;
    private String email;
    private String occupation;
    private String nationality;
    private String address;
    private String img;

    @Column(columnDefinition = "JSON")
    private String skills;
}
