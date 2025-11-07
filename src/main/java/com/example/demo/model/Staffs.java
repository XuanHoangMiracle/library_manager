package com.example.demo.model;

import com.example.demo.constant.LengthStaff;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "staffs")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Staffs {
    @Id
    @Column(name = "staff_id",updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID staff_id;

    @Column(name = "full_name",nullable = false,length = LengthStaff.FULL_NAME_MAX_LENGTH)
    String full_name;

    @Column(name = "email",nullable = false,length = LengthStaff.STAFF_EMAIL_MAX_LENGTH)
    String email;

    @Column(name = "role",nullable = false,length = LengthStaff.USER_ROLE_MAX_LENGTH,columnDefinition = "user")
    String role;

    @Column(name = "deleted", nullable = false)
    private boolean deleted = false;
}
