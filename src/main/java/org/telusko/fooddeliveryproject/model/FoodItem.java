package org.telusko.fooddeliveryproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.telusko.fooddeliveryproject.model.Role.FoodType;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private double price;
    private boolean available;
    @Enumerated(EnumType.STRING)
    private FoodType foodType = FoodType.VEG;
    private String imageUrl;
    private LocalDateTime createdDate;
    private int discountAmount;
    @ManyToOne
    private Restaurant restaurant;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }

    public double actualPrice() {
        return price - discountAmount;
    }

    public double getDiscountPrecentage() {
        return (discountAmount / price) * 100;
    }
}

