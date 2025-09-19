package com.codegym.springheathdeclaration.model;

import lombok.*;

import java.util.List;

//@AllArgsConstructor
//@NoArgsConstructor
//@Getter
//@Setter
//@ToString
public class HealthDeclaration {

    private String fullName;

    private Integer yearOfBirth;

    private String gender;

    private String nationality;

    private String idNumber;

    // Di chuyển
    private String vehicle;        // Tàu bay, Tàu thuyền, Ô tô, Khác
    private String vehicleNumber;  // Số hiệu phương tiện
    private String seatNumber;     // Số ghế
    private String departureDate;
    private String arrivalDate;
    private String travelHistory;  // Đến tỉnh/thành nào

    // Địa chỉ liên lạc

    private String province;

    private String district;

    private String ward;

    private String address;
    private String phone;


    private String email;

    // Triệu chứng
    private List<String> symptoms;

    // Lịch sử phơi nhiễm
    private List<String> exposures;

    public HealthDeclaration(String fullName, Integer yearOfBirth, String gender, String nationality, String idNumber, String vehicle, String vehicleNumber, String seatNumber, String departureDate, String arrivalDate, String travelHistory, String province, String district, String ward, String address, String phone, String email, List<String> symptoms, List<String> exposures) {
        this.fullName = fullName;
        this.yearOfBirth = yearOfBirth;
        this.gender = gender;
        this.nationality = nationality;
        this.idNumber = idNumber;
        this.vehicle = vehicle;
        this.vehicleNumber = vehicleNumber;
        this.seatNumber = seatNumber;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.travelHistory = travelHistory;
        this.province = province;
        this.district = district;
        this.ward = ward;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.symptoms = symptoms;
        this.exposures = exposures;
    }

    public HealthDeclaration() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getYearOfBirth() {
        return yearOfBirth;
    }

    public void setYearOfBirth(Integer yearOfBirth) {
        this.yearOfBirth = yearOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getVehicle() {
        return vehicle;
    }

    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getTravelHistory() {
        return travelHistory;
    }

    public void setTravelHistory(String travelHistory) {
        this.travelHistory = travelHistory;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(List<String> symptoms) {
        this.symptoms = symptoms;
    }

    public List<String> getExposures() {
        return exposures;
    }

    public void setExposures(List<String> exposures) {
        this.exposures = exposures;
    }
}
