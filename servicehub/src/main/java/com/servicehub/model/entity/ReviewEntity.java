package com.servicehub.model.entity;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="reviews") @Getter @Setter @NoArgsConstructor
public class ReviewEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="request_id",nullable=false,unique=true) private ServiceRequestEntity request;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="reviewer_id",nullable=false) private UserEntity reviewer;
 @Column(nullable=false) private Integer rating; @Column(columnDefinition="TEXT") private String comment;
 @Column(name="created_at",nullable=false,updatable=false) private LocalDateTime createdAt; @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
}
