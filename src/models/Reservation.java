package models;

import java.time.LocalDate;

public class Reservation {
    private int reservationId;
    private int vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public Reservation(int reservationId, int vehicleId, LocalDate startDate, LocalDate endDate, String status) {
        this.reservationId = reservationId;
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public int getReservationId() { return reservationId; }
    public int getVehicleId() { return vehicleId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getStatus() { return status; }
}