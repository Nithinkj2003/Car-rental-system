package com.carrental.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.carrental.entity.Booking;
import com.carrental.entity.Car;
import com.carrental.enums.AvailabilityStatus;
import com.carrental.repository.BookingRepository;
import com.carrental.repository.CarRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {
	@Autowired
    private  BookingRepository bookingRepository;
	@Autowired
	private CarRepository carRepository;

	public Booking saveBooking(Booking booking) {

		System.out.println("Booking = " + booking);
		System.out.println("Car = " + booking.getCar());
		
	    Car car = carRepository.findById(
	            booking.getCar().getId())
	            .orElseThrow(() ->
	                    new RuntimeException("Car Not Found"));

	    if (car.getAvailabilityStatus() != AvailabilityStatus.AVAILABLE) {
	        throw new RuntimeException("Car Not Available");
	    }

	    long days = ChronoUnit.DAYS.between(
	            booking.getStartDate(),
	            booking.getEndDate());

	    booking.setTotalAmount(
	            car.getRentPerDay()
	                    .multiply(java.math.BigDecimal.valueOf(days)));

	    car.setAvailabilityStatus(AvailabilityStatus.BOOKED);

	    carRepository.save(car);

	    return bookingRepository.save(booking);
	}
	
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}