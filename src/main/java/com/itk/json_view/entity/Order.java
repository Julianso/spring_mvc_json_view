package com.itk.json_view.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.itk.json_view.common.UserJsonViews;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "itk_order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Price cannot be empty")
    @Min(value = 1, message = "Price should bigger than 0")
    @JsonView(UserJsonViews.UserSummary.class)
    private Integer totalPrice;

    @ElementCollection
    @CollectionTable(name = "order_items", joinColumns = @JoinColumn(name = "order_id"))
    @Column(name = "item")
    @JsonView(UserJsonViews.UserSummary.class)
    private List<String> items;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id")
    @JsonView(UserJsonViews.UserSummary.class)
    private OrderStatus status;

}
