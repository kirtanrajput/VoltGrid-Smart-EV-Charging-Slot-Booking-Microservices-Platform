package com.example.demo.dto;

public class VehicleDto {
	Long id;
	Long userId;
	String vehicleModel;
	String registrationNumber;
	double batteryCapacityKwh;
	String connectorType;
	public final Long getId() {
		return id;
	}
	public final void setId(Long id) {
		this.id = id;
	}
	public final Long getUserId() {
		return userId;
	}
	public final void setUserId(Long userId) {
		this.userId = userId;
	}
	public final String getVehicleModel() {
		return vehicleModel;
	}
	public final void setVehicleModel(String vehicleModel) {
		this.vehicleModel = vehicleModel;
	}
	public final String getRegistrationNumber() {
		return registrationNumber;
	}
	public final void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	public final double getBatteryCapacityKwh() {
		return batteryCapacityKwh;
	}
	public final void setBatteryCapacityKwh(double batteryCapacityKwh) {
		this.batteryCapacityKwh = batteryCapacityKwh;
	}
	public final String getConnectorType() {
		return connectorType;
	}
	public final void setConnectorType(String connectorType) {
		this.connectorType = connectorType;
	}
	
	
}
