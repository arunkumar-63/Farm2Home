package com.fame.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer customerId;
	
	@OneToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	private String address;
	
	@OneToMany(mappedBy = "customer")
	private List<Reviews> reviews;
	
	@OneToOne(mappedBy = "customer")
	private Cart cart;
	
	@OneToMany(mappedBy = "customer")
	private List<Orders> orders;
	

}
