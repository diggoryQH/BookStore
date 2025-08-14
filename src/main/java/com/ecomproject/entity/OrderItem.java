package com.ecomproject.entity;

import com.ecomproject.entity.keys.KeyOrderItem;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity(name = "order_item")
public class OrderItem {
    @EmbeddedId
    private KeyOrderItem keyOrderItem;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "price")
    private int price;

    @Column(name = "note")
    private String note;

    @ManyToOne
    @JoinColumn(name = "order_id",insertable = false, updatable = false)
    private Orders orders;

    @ManyToOne
    @JoinColumn(name = "product_id",insertable = false,updatable = false)
    private Product product;

    @Column(name = "create_date")
    private Date createDate;


}
