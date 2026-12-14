package com.rc.project1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "AC_Details")
public class AC {
	@Id
	private int id;
	@Column(name= "ac_brand")
	private String brand;
	@Column(name="ac_capacity")
	private int cap;
}
