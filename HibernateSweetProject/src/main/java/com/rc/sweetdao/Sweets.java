package com.rc.sweetdao;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Sweets {
  @Id
  int id;
  String name;
  double price;
  int quantity;
  String brand;
}