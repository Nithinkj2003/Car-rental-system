package com.carrental.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.carrental.enums.AvailabilityStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cars")
//@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Car {

   
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String carNumber;

    private String color;

    private BigDecimal rentPerDay;

    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus;

    @ManyToOne
    @JoinColumn(name = "variant_id")
    @JsonIgnore
    private Variant variant;

    @OneToMany(mappedBy = "car")
    @JsonIgnore
    private List<Booking> bookings;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
//    public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public String getCarNumber() {
//		return carNumber;
//	}
//
//	public void setCarNumber(String carNumber) {
//		this.carNumber = carNumber;
//	}
//
//	public String getColor() {
//		return color;
//	}
//
//	public void setColor(String color) {
//		this.color = color;
//	}
//
//	public BigDecimal getRentPerDay() {
//		return rentPerDay;
//	}
//
//	public void setRentPerDay(BigDecimal rentPerDay) {
//		this.rentPerDay = rentPerDay;
//	}
//
//	public AvailabilityStatus getAvailabilityStatus() {
//		return availabilityStatus;
//	}
//
//	public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
//		this.availabilityStatus = availabilityStatus;
//	}
//
//	public Variant getVariant() {
//		return variant;
//	}
//
//	public void setVariant(Variant variant) {
//		this.variant = variant;
//	}
//
//	public List<Booking> getBookings() {
//		return bookings;
//	}
//
//	public void setBookings(List<Booking> bookings) {
//		this.bookings = bookings;
//	}
//
//	public LocalDateTime getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(LocalDateTime createdAt) {
//		this.createdAt = createdAt;
//	}
//
//	public LocalDateTime getUpdatedAt() {
//		return updatedAt;
//	}
//
//	public void setUpdatedAt(LocalDateTime updatedAt) {
//		this.updatedAt = updatedAt;
//	}

}