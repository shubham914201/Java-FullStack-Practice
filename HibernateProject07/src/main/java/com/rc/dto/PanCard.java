package com.rc.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name="PanCard")
public class PanCard {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
   private int id;
   private String number;
   private String address;

   
}
