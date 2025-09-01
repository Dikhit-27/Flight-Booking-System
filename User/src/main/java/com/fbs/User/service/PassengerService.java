package com.fbs.User.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fbs.User.entity.Passengers;
import com.fbs.User.exception.PassengerNotFoundException;
import com.fbs.User.repo.PassengerRepository;

@Service
public class PassengerService {

	@Autowired
	private PassengerRepository passengerRepo;

	public Passengers logIn(String username, String password) {

		Passengers passenger = passengerRepo.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("Invalid password or username"));

		if (!passenger.getPassword().equals(password)) {
			throw new RuntimeException("Invalid password or username");
		}

		return passenger;

	}
	
	
	public Passengers addPassenger(Passengers passenger) {
		return passengerRepo.save(passenger);
	}
	
	
	public Passengers updatePassenger(Passengers passenger) {
		passengerRepo.findById(passenger.getId()).orElseThrow(()->new PassengerNotFoundException("No passenger with this username"));
		return passengerRepo.save(passenger);
	}
	
	public String deletePassenger(String username) {
		passengerRepo.findByUsername(username).orElseThrow(()->new PassengerNotFoundException("No passenger with this username"));
		passengerRepo.deleteByUsername(username);
		return "Successfully Deleted";
	}
}
