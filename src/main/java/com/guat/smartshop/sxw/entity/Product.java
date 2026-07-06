package com.guat.smartshop.sxw.entity;

import lombok.Data;

@Data
public class Product {
    private Integer id;
    private String name;
    private Double price;
    private String descp;
    private Integer catId;
    private String categoryName;
}