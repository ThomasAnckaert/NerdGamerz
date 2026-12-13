package com.spring.NerdGamerz.data_access.entity;
import jakarta.persistence.*;

@org.hibernate.annotations.DynamicInsert
@Entity
@Table(name = "`user`")
public class UserEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column
    private String firstname;
    @Column
    private String lastname;
    @Column
    private String password;
    @Column
    private String phone;
    @Column
    private String deliveryAddress;
    @Column(unique = true)
    private String email;
    @Column(unique = true)
    private boolean enabled;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "authority_id")
    private AuthorityEntity authority;

    public UserEntity(Integer id, String email, String deliveryAddress, String phone, String password, String lastname, String firstname) {
        this.id = id;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.phone = phone;
        this.password = password;
        this.lastname = lastname;
        this.firstname = firstname;
        this.enabled = true;
    }

    public UserEntity() {
        this(null, null, null, null, null, null, null);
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

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public AuthorityEntity getAuthority() { return authority; }

    public void setAuthority(AuthorityEntity authority) { this.authority = authority; }

}