package com.itk.json_view.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.itk.json_view.common.UserJsonViews;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "itk_order_status")
public class OrderStatus {

    @Id
    private Long id;

    @NotBlank(message = "Status should not be empty")
    @JsonView(UserJsonViews.UserSummary.class)
    private String status;

}
