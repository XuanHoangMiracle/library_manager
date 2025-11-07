package com.example.demo.model;

import com.example.demo.constant.FieldLength;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
//@Builder
public class Users {
    @Id
    @Column(name = "id",updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "name",nullable = false,length = FieldLength.USER_NAME_MAX_LENGTH)
    String name;

    @Column(name = "address",length = FieldLength.USER_ADDRESS_MAX_LENGTH)
    String address;

    @Column(name = "phone",nullable = false,unique = true,length = FieldLength.USER_PHONE_MAX_LENGTH)
    String phone;
}
