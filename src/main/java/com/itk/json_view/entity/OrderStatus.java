package com.itk.json_view.entity;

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
    private String status;

}
