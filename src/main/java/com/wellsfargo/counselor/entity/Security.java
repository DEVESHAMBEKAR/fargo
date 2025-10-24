package com.wellsfargo.counselor.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "securities")
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "ticker", nullable = false, unique = true)
    private String ticker;

    @Column(name = "category", nullable = false)
    private String category;

    // A security can be part of many holdings.
    @OneToMany(mappedBy = "security")
    private List<Holding> holdings;

    public Security() {}

    public Security(String name, String ticker, String category) {
        this.name = name;
        this.ticker = ticker;
        this.category = category;
    }

    // Getters & Setters...
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTicker() { return ticker; }
    public String getCategory() { return category; }
    public List<Holding> getHoldings() { return holdings; }

    public void setName(String name) { this.name = name; }
    public void setTicker(String ticker) { this.ticker = ticker; }
    public void setCategory(String category) { this.category = category; }
    public void setHoldings(List<Holding> holdings) { this.holdings = holdings; }
}