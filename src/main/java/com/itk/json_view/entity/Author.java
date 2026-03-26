package com.itk.json_view.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.itk.json_view.common.AuthorJsonViews;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "itk_author")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Author name cannot be empty")
    private String name;

    @ManyToMany(mappedBy = "authors")
    @JsonView(AuthorJsonViews.AuthorSummary.class)
    private List<Book> books;
}
