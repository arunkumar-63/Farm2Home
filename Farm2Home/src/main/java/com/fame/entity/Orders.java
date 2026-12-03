package com.fame.entity;

import java.time.LocalDate;
import java.util.List;

import com.fame.enums.OrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class Orders {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer orderId;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;
	
	private Double total;
	
	@Enumerated(EnumType.STRING)
	private OrderStatus status;
	
	
	@OneToOne(mappedBy = "order")
	private Payment payment;
	
	@OneToMany(mappedBy = "order")
	private List<OrderItems> orderItems;
	
	private LocalDate orderDate;

	@OneToOne(mappedBy = "order")
	private Deliveries delivery;
}
