package com.ecomproject.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity(name="users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="phone")
    private String userName;

    @Column(name="password")
    private String password;

    @Column(name = "status")
    private Integer status;

    @Column(name="full_name")
    private String fullName;

    @Column(name="join_date")
    private String createDate;

    @Column(name = "verify_code")
    private String verifyCode;

    @Column(name = "create_code_at")
    private Timestamp createCodeAt;

    @ManyToOne
    @JoinColumn(name="user_type")
    private Roles roles;

    @Column(name = "email")
    private String email;

    @Column(name = "address")
    private String address;

    @OneToMany(mappedBy = "users")
    private Set<Orders> listOrders;

    @OneToOne(mappedBy = "user")
    private Cart cart;

}
