package com.fame.entity;

import java.time.LocalDate;

import com.fame.enums.DeliveryStatus;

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


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Deliveries {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer deliveryId;
	
	@OneToOne
	@JoinColumn(name = "order_id")
	private Orders order;
	
	private String deliveryPerson;
	
	private LocalDate deliveryDate;
	
	@Enumerated(EnumType.STRING)
	private DeliveryStatus deliveryStatus;
	

}
