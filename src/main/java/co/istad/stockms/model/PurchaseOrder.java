package co.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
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

    @Column(nullable = false, unique = true, length = 30)
    private String poNumber;

    @ManyToOne
    private Supplier supplier;
    @ManyToOne
    private Warehouse warehouse;

    @ManyToOne
    private User createBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PurchaseOrderStatus status;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Column(length = 150)
    private String note;

    @Column(nullable = false)
    private Instant orderDate;

    private Instant expectedData;

    private Instant receivedAt;

    @Column(nullable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @OneToMany(mappedBy = "purchaseOrder", cascade =
            CascadeType.ALL, orphanRemoval = true)
    private List<PurchaseOrderDetail> orderDetails;

}
