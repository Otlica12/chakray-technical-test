package com.chakray.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "user")
public class User {

    @Id
    private String id;

    @Column(unique = true)
    private String email;
    private String name;
    @Pattern(regexp = "^(\\+\\d{1,3})?\\d{10}$", message = "Invalid format")
    private String phone;
    private String password;

    @Column(unique = true)
    @Pattern(regexp = "^[A-ZÑ&]{3,4}\\d{6}[A-Z0-9]{3}$", message = "Invalid format")
    private String taxId;
    private String createdAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Address> addresses;
}
