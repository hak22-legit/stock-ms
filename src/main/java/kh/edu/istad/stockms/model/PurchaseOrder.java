package kh.edu.istad.stockms.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String purchaseOrderNumber;

    @Column(nullable = false)
    private Instant orderDate;

    private String status;

    @Column(nullable = false)
    private Double totalAmount;

    @Column(length = 150)
    private String note;

    @Column(nullable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "purchaseOrder")
    private List<PurchaseOrderDetail> purchaseOrderDetails;
}
