package com.example.demo.dto;

public class StationDto {
Long id;
	
	String stationName;
	String stationLocation;
	String chargerType;
	double powerRatingKw;
	double ratePerUnit;
	String status;
	public final Long getId() {
		return id;
	}
	public final void setId(Long id) {
		this.id = id;
	}
	public final String getStationName() {
		return stationName;
	}
	public final void setStationName(String stationName) {
		this.stationName = stationName;
	}
	public final String getStationLocation() {
		return stationLocation;
	}
	public final void setStationLocation(String stationLocation) {
		this.stationLocation = stationLocation;
	}
	public final String getChargerType() {
		return chargerType;
	}
	public final void setChargerType(String chargerType) {
		this.chargerType = chargerType;
	}
	public final double getPowerRatingKw() {
		return powerRatingKw;
	}
	public final void setPowerRatingKw(double powerRatingKw) {
		this.powerRatingKw = powerRatingKw;
	}
	public final double getRatePerUnit() {
		return ratePerUnit;
	}
	public final void setRatePerUnit(double ratePerUnit) {
		this.ratePerUnit = ratePerUnit;
	}
	public final String getStatus() {
		return status;
	}
	public final void setStatus(String status) {
		this.status = status;
	}
	
	
}
