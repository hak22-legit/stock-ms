package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String skuCode;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal priceOut;

    @Column(nullable = false)
    private Boolean isAvailable;

    private Integer alterQuantity;

    private String unitOfMeasure; // unit dea toch jeang ke

    @ManyToOne
    private Category category; // category id

    @ManyToOne
    private Supplier supplier;



}
