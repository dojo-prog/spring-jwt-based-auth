package com.doj0.jwt_based_auth.user.entity;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.generator.EventType;

import com.doj0.jwt_based_auth.user.enums.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @Generated(event = EventType.INSERT)
    @Column(nullable = false, updatable = false)
    private UUID id; 

    @Column(nullable = false, length = 255)
    private String email; 
    
    @Column(nullable = false, length = 72)
    private String password; 

    @Column(name = "first_name", nullable = false, length = 150)
    private String firstName; 

    @Column(name = "last_name", nullable = false, length = 150)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private UserRole role; 
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt; 

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt; 
}
