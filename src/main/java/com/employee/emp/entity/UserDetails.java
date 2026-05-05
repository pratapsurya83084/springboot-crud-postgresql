package com.employee.emp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="user_Details")
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    Long id;
    @Column(name = "Usernames")
    String username;
    @Column(name="Emails")
    String email;
}
