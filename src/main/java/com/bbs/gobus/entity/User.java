package com.bbs.gobus.entity;

import com.bbs.gobus.dto.Role;
import com.bbs.gobus.dto.UserDto;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
public class User {
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String username;
    @Column(nullable = false,unique = true)
    private String password;
     @Column(nullable = false,unique = true)
    private String email;
     @Column(nullable = false,unique = true)
    private Long mobile;
    @Enumerated(EnumType.STRING)
    private Role role;

    
 public User(UserDto dto) {
    this.username = dto.getName();
    this.email = dto.getEmail();
    this.mobile = dto.getMobile();
    this.role =Role.valueOf(dto.getRole());
    this.password =AES.encrypt(dto.getPassword());
    }


 public Long getId() {
	return id;
 }


 public void setId(Long id) {
	this.id = id;
 }


 public String getUsername() {
	return username;
 }


 public void setUsername(String username) {
	this.username = username;
 }


 public String getPassword() {
	return password;
 }


 public void setPassword(String password) {
	this.password = password;
 }


 public String getEmail() {
	return email;
 }


 public void setEmail(String email) {
	this.email = email;
 }


 public Long getMobile() {
	return mobile;
 }


 public void setMobile(Long mobile) {
	this.mobile = mobile;
 }


 public Role getRole() {
	return role;
 }


 public void setRole(Role role) {
	this.role = role;
 }
    
}
