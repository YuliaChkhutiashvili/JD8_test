package com.example.demo.model;
import lombok.Data;
import java.util.*;
@Data
public class User {
    private final String id = UUID.randomUUID().toString();
    private String username;
    private String password; // в примере — plaintext или bcrypt
    private boolean active = true;
    private Set<Role> roles = new HashSet<>();
    private List<Order> orders = new ArrayList<>();
}
