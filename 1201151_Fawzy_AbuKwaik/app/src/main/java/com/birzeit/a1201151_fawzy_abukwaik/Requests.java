package com.birzeit.a1201151_fawzy_abukwaik;

import java.util.Date;

public class Requests {
    private int requestId;
    private String studentName;
    private String studentId;
    private String equipmentName;
    private String equipmentCategory;
    private int quantity;
    private String borrowingDate;
    private String expectedReturnDate;
    private String phone;
    private String purpose;

    public Requests() {
    }

    public Requests(int requestId, String studentName, String studentId, String equipmentName, String equipmentCategory, int quantity, String borrowingDate, String expectedReturnDate, String phone, String purpose) {
        this.requestId = requestId;
        this.studentName = studentName;
        this.studentId = studentId;
        this.equipmentName = equipmentName;
        this.equipmentCategory = equipmentCategory;
        this.quantity = quantity;
        this.borrowingDate = borrowingDate;
        this.expectedReturnDate = expectedReturnDate;
        this.phone = phone;
        this.purpose = purpose;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getEquipmentCategory() {
        return equipmentCategory;
    }

    public void setEquipmentCategory(String equipmentCategory) {
        this.equipmentCategory = equipmentCategory;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(String borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public String getExpectedReturnDate() {
        return expectedReturnDate;
    }

    public void setExpectedReturnDate(String expectedReturnDate) {
        this.expectedReturnDate = expectedReturnDate;
    }

    public String getPhone() {
        return phone;
    }


    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    @Override
    public String toString() {
        return "Requests{" +
                "requestId=" + requestId +
                ", studentName='" + studentName + '\'' +
                ", studentId=" + studentId +
                ", equipmentName='" + equipmentName + '\'' +
                ", equipmentCategory='" + equipmentCategory + '\'' +
                ", quantity=" + quantity +
                ", borrowingDate=" + borrowingDate +
                ", expectedReturnDate=" + expectedReturnDate +
                ", phone='" + phone + '\'' +
                ", purpose='" + purpose + '\'' +
                '}';
    }
}
