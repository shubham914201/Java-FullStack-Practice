package com.rc.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name="person")
public class Person {
	  @Id
	  @GeneratedValue(strategy=GenerationType.IDENTITY)
      private int id;
      private String name;
      private int age;
      @OneToOne(cascade=CascadeType.ALL)
      @JoinColumn(name="pid")
      private PanCard pancard;
      
}

// cascade  to do crud operation
