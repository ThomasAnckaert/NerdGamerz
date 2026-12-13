package com.spring.NerdGamerz.data_access.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "cart")
public class CartEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @JoinColumn(name="customer_id")
    @ManyToOne
    private UserEntity customer;
    @Column(name="is_paid")
    private boolean isPaid;
    @Column(name="paid_price")
    private Double paidPrice;
    @JoinColumn(name="promocode")
    @ManyToOne(optional = true)
    private PromocodeEntity promocode;

    public CartEntity(Integer id, UserEntity customer, boolean isPaid, PromocodeEntity promocode, Double paidPrice) {
        this.id = id;
        this.customer = customer;
        this.isPaid = isPaid;
        this.promocode = promocode;
        this.paidPrice = paidPrice;
    }

    public CartEntity() {
        this.id = null;
        this.customer = null;
        this.isPaid = false;
        this.promocode = null;
        this.paidPrice = null;
    }

    public Double getPaidPrice() {
        return paidPrice;
    }

    public void setPaidPrice(Double paidPrice) {
        this.paidPrice = paidPrice;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public UserEntity getCustomer() {
        return customer;
    }

    public void setCustomer(UserEntity customer) {
        this.customer = customer;
    }

    public boolean isIs_paid() {
        return isPaid;
    }

    public void setIs_paid(boolean isPaid) {
        this.isPaid = isPaid;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public PromocodeEntity getPromocode() {
        return promocode;
    }

    public void setPromocode(PromocodeEntity promocode) {
        this.promocode = promocode;
    }
}