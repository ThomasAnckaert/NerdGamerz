package com.spring.NerdGamerz.model;

import org.springframework.context.annotation.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.Collection;


public class User implements UserDetails {
    private String firstname;
    private String lastname;
    private String password;
    private String phone;
    private String deliveryAddress;
    private Integer id;
    @Email
    private String email;
    private Boolean enabled;
    private String passwordConfirm;
    private List<Authority> authorities;

    public User() {
        this.firstname = null;
        this.lastname = null;
        this.password = null;
        this.phone = null;
        this.deliveryAddress = null;
        this.id = null;
        this.email = null;
        this.passwordConfirm = null;
    }

    public User(String firstname, String lastname, String password, String phone, String deliveryAddress, Integer id, String email) {

        this.firstname = firstname;
        this.lastname = lastname;
        this.password = password;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
        this.id = id;
        this.email = email;
        this.enabled = true;
    }

    public User(String firstname, String lastname, String password, String phone, String deliveryAddress, Integer id, String email, String passwordConfirm) {

        this.firstname = firstname;
        this.lastname = lastname;
        this.password = password;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
        this.id = id;
        this.email = email;
        this.enabled = true;
        this.passwordConfirm = passwordConfirm;
    }

    public boolean everythingIsFine() throws Exception{
        if(firstname.isEmpty() || firstname == null) throw new Exception("Firstname is required");
        if(password.isEmpty() || password == null) throw new Exception("Password is required");
        if(email.isEmpty() || email == null) throw new Exception("Email is required");
        //if(!email.contains("@") || !email.contains(".")) throw new Exception("Email format is invalid");
        if(password.length() < 8 || password.length() > 20) throw new Exception("Password must be between 8 and 20 characters");
        if(!password.equals(passwordConfirm)) throw new Exception("Passwords must be the same");
        return true;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordConfirm() {
        return passwordConfirm;
    }

    public void setPasswordConfirm(String passwordConfirm) {
        this.passwordConfirm = passwordConfirm;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }
    public List<Authority> getAuthoritiesList() {
        return this.authorities;
    }

    public void setAuthorities(List<Authority> authorities) {
        this.authorities = authorities;
    }
}
