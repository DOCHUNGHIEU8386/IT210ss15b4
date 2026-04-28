package raia.edu.it210ss15b4.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String categoryName;

    private Double price;

    private String status; // ACTIVE / INACTIVE

    // getter/setter
}