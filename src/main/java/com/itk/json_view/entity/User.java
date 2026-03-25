package com.itk.json_view.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.itk.json_view.common.UserJsonViews;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "itk_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(UserJsonViews.UserSummary.class)
    private Long id;

    @JsonView(UserJsonViews.UserSummary.class)
    @NotBlank(message = "User name cannot be blank")
    private String name;

    @JsonView(UserJsonViews.UserSummary.class)
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Not valid mail")
    private String email;

    @JsonView(UserJsonViews.UserSummary.class)
    @NotBlank(message = "City cannot be blank")
    private String city;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonView(UserJsonViews.UserDetails.class)
    private List<Order> orders;

}
