package com.fame.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.fame.enums.Availability;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
public class Products {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer productId;
	
	@Column(nullable = false)
	private String productName;
	
	private Double price;
	
	private  Integer quantity;
	
	@ManyToOne
	@JoinColumn(name = "farmer_id")
	private Farmer farmer;
	
	@OneToMany(mappedBy = "product")
	private List<Reviews> review;
	
	@OneToMany(mappedBy = "product")
	private List<OrderItems> orderItems;
	
	@OneToMany(mappedBy = "product")
	private List<CartItems> cartItems;
	
	@ManyToOne
	@JoinColumn(name = "category_id")
	private Category category;
	
	private String image;
	
	@Enumerated(EnumType.STRING)
	private Availability availabilityStatus;
	
	private LocalDate createdAt;
}
