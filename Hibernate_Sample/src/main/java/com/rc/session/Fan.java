package com.rc.session;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table
public class Fan {
	    @Id
	    private int id;
	    private String brand;
	    private double price;
	    private int noOfWings; 
	    
	}

