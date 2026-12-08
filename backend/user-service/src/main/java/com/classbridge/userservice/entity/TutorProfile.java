package com.classbridge.userservice.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tutor_profile")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TutorProfile {

    @Id
    @Column(name = "user_id")
    private UUID userId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Setter
    @Column(name = "bio", columnDefinition = "TEXT")
    private String bio;

    @Setter
    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "subjects", columnDefinition = "TEXT[]", nullable = false)
    private List<String> subjects = new ArrayList<>();

    public TutorProfile(User user, String bio, List<String> subjects) {
        this.user = user;
        this.bio = bio;
        this.subjects = (subjects != null) ? subjects : new ArrayList<>();
    }
}