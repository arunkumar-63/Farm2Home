package com.fame.entity;

import java.time.LocalDate;

import com.fame.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
public class Payment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer paymentId;
	
	@OneToOne
	@JoinColumn(name = "order_id")
	private Orders order;
	
	private String paymentMethod;
	
	private LocalDate paymentDate;
	
	@Enumerated(EnumType.STRING)
	private PaymentStatus status;
	
	private Double amount;
	
	@Column(nullable = false,unique = true)
	private String transactionId;
}
