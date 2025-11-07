package com.example.demo.model;

import com.example.demo.constant.FieldLength;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "publishers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(exclude = "books")
public class Publisher {
    @Id
    @Column(name = "publisher_id",updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID publisher_id;

    @Column(name = "name",nullable = false,unique = true,length = FieldLength.PUBLISHER_NAME_MAX_LENGHT)
    String name;

    @Column(name = "address",length = FieldLength.PUBLISHER_ADDRESS_MAX_LENGHT)
    String address;

    @OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Book> books = new ArrayList<>();
}
