package com.mahdibou.product;

import com.mahdibou.product.product.Product;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Setter
@Entity
public class Category {
    @Id
    @GeneratedValue
    private  Integer id ;
    private String name ;
    private String description;
    @OneToMany(mappedBy = "category" ,cascade = CascadeType.REMOVE)
    private List<Product>products;
}
