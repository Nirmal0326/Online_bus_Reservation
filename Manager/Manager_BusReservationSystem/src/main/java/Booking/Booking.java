package Booking;

public class Booking {
    private int id;
    private String passengerName;
    private String busNumber;
    private String date;
	public Booking(int id, String passengerName, String busNumber, String date) {
		super();
		this.id = id;
		this.passengerName = passengerName;
		this.busNumber = busNumber;
		this.date = date;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPassengerName() {
		return passengerName;
	}
	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}
	public String getBusNumber() {
		return busNumber;
	}
	public void setBusNumber(String busNumber) {
		this.busNumber = busNumber;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}

}