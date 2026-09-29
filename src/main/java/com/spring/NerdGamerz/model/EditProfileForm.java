package com.spring.NerdGamerz.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EditProfileForm {
    @NotBlank
    private String firstname;
    private String lastname;
    @NotBlank
    @Size(min = 8, max = 20)
    private String password;
    private String phone;
    private String deliveryAddress;
    private Integer id;
    @Email
    @NotBlank
    private String email;
    private Boolean enabled;
    private String passwordConfirm;

    public boolean everythingIsFine() throws Exception{
        if(firstname.isEmpty() || firstname == null) throw new Exception("Firstname is required");
        if(password.isEmpty() || password == null) throw new Exception("Password is required");
        if(passwordConfirm.isEmpty() || passwordConfirm == null) throw new Exception("Confirm password is required");
        if(email.isEmpty() || email == null) throw new Exception("Email is required");
        if(password.length() < 8 || password.length() > 20) throw new Exception("Password must be between 8 and 20 characters");
        if(!password.equals(passwordConfirm)) throw new Exception("Passwords are not the same");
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getPasswordConfirm() {
        return passwordConfirm;
    }

    public void setPasswordConfirm(String passwordConfirm) {
        this.passwordConfirm = passwordConfirm;
    }
}
