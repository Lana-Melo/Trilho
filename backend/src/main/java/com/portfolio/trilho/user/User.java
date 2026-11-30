package com.portfolio.trilho.user;

import com.portfolio.trilho.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User extends BaseEntity {
    private String name;
    private String email;
    // improve later!!!!!!
    private String password;
}
