package com.wellsfargo.counselor.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "holdings")
public class Holding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many holdings can belong to one portfolio.
    @ManyToOne
    @JoinColumn(name = "portfolio_id", nullable = false)
    private Portfolio portfolio;

    // Many holdings can reference the same security.
    @ManyToOne
    @JoinColumn(name = "security_id", nullable = false)
    private Security security;

    @Column(name = "purchase_date", nullable = false)
    private LocalDate purchaseDate;

    @Column(name = "purchase_price", nullable = false)
    private BigDecimal purchasePrice;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    public Holding() {}

    public Holding(Portfolio portfolio, Security security, LocalDate purchaseDate, BigDecimal purchasePrice, int quantity) {
        this.portfolio = portfolio;
        this.security = security;
        this.purchaseDate = purchaseDate;
        this.purchasePrice = purchasePrice;
        this.quantity = quantity;
    }

    // Getters & Setters...
    public Long getId() { return id; }
    public Portfolio getPortfolio() { return portfolio; }
    public Security getSecurity() { return security; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public int getQuantity() { return quantity; }

    public void setPortfolio(Portfolio portfolio) { this.portfolio = portfolio; }
    public void setSecurity(Security security) { this.security = security; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
    public void setPurchasePrice(BigDecimal purchasePrice) { this.purchasePrice = purchasePrice; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
