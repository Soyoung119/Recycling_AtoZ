package com.example.RecyclingApp.entity;

import com.example.RecyclingApp.dto.CommunityDTO;
import lombok.*;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="community_table")
public class CommunityEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20, nullable = false)
    private String firstname;

    private String title;

    @Column(length = 500, nullable = false)
    private String textarea;

    private int views;

    private boolean fileAttached;

    @OneToMany(mappedBy = "communityEntity", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CommunityFileEntity> communityFileEntityList = new ArrayList<>();

    @OneToMany(mappedBy = "communityEntity", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CommentEntity> commentEntityList = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private MemberEntity memberEntity;
}
