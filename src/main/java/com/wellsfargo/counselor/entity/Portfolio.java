package com.wellsfargo.counselor.entity;
import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "portfolios")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "portfolio_name", nullable = false)
    private String portfolioName;

    @Column(name = "creation_date")
    private LocalDateTime creationDate;

    // A portfolio belongs to one client. This is the owning side of the one-to-one relationship.
    @OneToOne
    @JoinColumn(name = "client_id", unique = true)
    private Client client;

    // A portfolio can contain many holdings.
    @OneToMany(mappedBy = "portfolio")
    private List<Holding> holdings;

    public Portfolio() {}

    public Portfolio(String portfolioName, Client client) {
        this.portfolioName = portfolioName;
        this.client = client;
        this.creationDate = LocalDateTime.now();
    }

    // Getters & Setters...
    public Long getId() { return id; }
    public String getPortfolioName() { return portfolioName; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public Client getClient() { return client; }
    public List<Holding> getHoldings() { return holdings; }

    public void setPortfolioName(String portfolioName) { this.portfolioName = portfolioName; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }
    public void setClient(Client client) { this.client = client; }
    public void setHoldings(List<Holding> holdings) { this.holdings = holdings; }
}