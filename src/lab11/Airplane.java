package lab11;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Airplane {
	private String flightNumber;
	private String destination;
	private LocalTime scheduledDeparture;
	private int delayMinutes; // tổng số phút bị trễ

	private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

	public Airplane(String flightNumber, String destination, LocalTime scheduledDeparture) {
		this.flightNumber = flightNumber;
		this.destination = destination;
		this.scheduledDeparture = scheduledDeparture;
		this.delayMinutes = 0;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public String getDestination() {
		return destination;
	}

	public LocalTime getScheduledDeparture() {
		return scheduledDeparture;
	}

	public int getDelayMinutes() {
		return delayMinutes;
	}

	public void setFlightNumber(String flightNumber) {
		if (flightNumber == null || flightNumber.isBlank()) {
			throw new IllegalArgumentException("Flight number không hợp lệ.");
		}
		this.flightNumber = flightNumber;
	}

	public void setDestination(String destination) {
		if (destination == null || destination.isBlank()) {
			throw new IllegalArgumentException("Destination không hợp lệ.");
		}
		this.destination = destination;
	}

	public void setScheduledDeparture(LocalTime scheduledDeparture) {
		if (scheduledDeparture == null) {
			throw new IllegalArgumentException("Scheduled departure không hợp lệ.");
		}
		this.scheduledDeparture = scheduledDeparture;
	}

	public void delay(int minutes) {
		if (minutes < 0) {
			throw new IllegalArgumentException("Số phút delay phải >= 0.");
		}
		this.delayMinutes += minutes;
		this.scheduledDeparture = this.scheduledDeparture.plusMinutes(minutes);
		System.out.println("Flight " + flightNumber + " delayed by " + minutes + " minutes.");
	}

	public void checkStatus() {
		if (delayMinutes <= 0) {
			System.out.println("Flight " + flightNumber + " to " + destination + " is ON TIME at "
					+ TIME_FMT.format(scheduledDeparture) + ".");
		} else {
			System.out.println("Flight " + flightNumber + " to " + destination + " is DELAYED (" + delayMinutes
					+ " mins). New departure: " + TIME_FMT.format(scheduledDeparture) + ".");
		}
	}
}
