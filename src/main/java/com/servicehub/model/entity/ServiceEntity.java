package com.servicehub.model.entity;
import jakarta.persistence.*; import lombok.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="services") @Getter @Setter @NoArgsConstructor
public class ServiceEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false) private String title;
 @Column(nullable=false,columnDefinition="TEXT") private String description; @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
 @Column(nullable=false) private String category; @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="provider_id",nullable=false) private UserEntity provider;
 @Column(name="is_active",nullable=false) private boolean active=true; @Column(name="created_at",nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public UserEntity getProvider(){return provider;} public void setProvider(UserEntity v){provider=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;} public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
