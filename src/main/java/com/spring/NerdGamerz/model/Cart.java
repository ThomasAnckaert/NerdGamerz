package com.spring.NerdGamerz.model;

public class Cart {
    private Integer id;
    private User customer;
    private boolean isPaid;
    private Promocode promocode;
    private Double paidPrice;

    public Cart(Integer id, User customer, boolean isPaid, Promocode promocode, Double paidPrice) {
        this.id = id;
        this.customer = customer;
        this.isPaid = isPaid;
        this.promocode = promocode;
        this.paidPrice = paidPrice;
    }

    public Cart(Integer id, User customer, boolean isPaid) {
        this.id = id;
        this.customer = customer;
        this.isPaid = isPaid;
        this.promocode = null;
        this.paidPrice = null;
    }

    public Cart() {
        this.id = null;
        this.customer = null;
        this.isPaid = false;
        this.promocode = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getCustomer() {
        return customer;
    }

    public Promocode getPromocode() {
        return promocode;
    }

    public void setPromocode(Promocode promocode) {
        this.promocode = promocode;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public Double getPaidPrice() {
        return paidPrice;
    }

    public void setPaidPrice(Double paidPrice) {
        this.paidPrice = paidPrice;
    }
}
