package com.servicehub.model.entity;
import jakarta.persistence.*; import lombok.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="service_requests") @Getter @Setter @NoArgsConstructor
public class ServiceRequestEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="service_id",nullable=false) private ServiceEntity service;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="client_id",nullable=false) private UserEntity client;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private RequestStatus status=RequestStatus.PENDING; private LocalDateTime scheduledAt;
 @Column(columnDefinition="TEXT") private String notes; @Column(nullable=false,precision=12,scale=2) private BigDecimal totalPrice;
 @Column(name="created_at",nullable=false,updatable=false) private LocalDateTime createdAt; @Column(name="updated_at",nullable=false) private LocalDateTime updatedAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();updatedAt=createdAt;} @PreUpdate void onUpdate(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long v){id=v;} public ServiceEntity getService(){return service;} public void setService(ServiceEntity v){service=v;} public UserEntity getClient(){return client;} public void setClient(UserEntity v){client=v;} public RequestStatus getStatus(){return status;} public void setStatus(RequestStatus v){status=v;} public LocalDateTime getScheduledAt(){return scheduledAt;} public void setScheduledAt(LocalDateTime v){scheduledAt=v;} public String getNotes(){return notes;} public void setNotes(String v){notes=v;} public BigDecimal getTotalPrice(){return totalPrice;} public void setTotalPrice(BigDecimal v){totalPrice=v;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
