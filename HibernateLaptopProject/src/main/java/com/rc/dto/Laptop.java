package com.rc.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Laptop")
public class Laptop {
	
	  @Id
	  @GeneratedValue(strategy=GenerationType.IDENTITY)
	  private int id;
      private String color;
//      private String Brand;
      private double price;
      
//      @Entity
//      @Table(name="Laptop")
//      public class Laptop {
//
//          @Id
//          private int id;
//          private String brand;
          

//          public Laptop() {
//          }
//
//          public Laptop(int id, String brand, double price) {
//              this.id = id;
//              this.brand = brand;
//              this.price = price;
//          }
//
//          // Generate Getters & Setters
//
//          @Override
//          public String toString() {
//              return id + " " + brand + " " + price;
//          }
      }
