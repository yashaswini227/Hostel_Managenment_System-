package com.yashaswini.hostel.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class HostelStudentDTO {
 private Integer studentId;
 @NotBlank @Size(max=100) private String studentName;
 @NotBlank @Pattern(regexp="^[A-Za-z0-9-]{1,10}$", message="Room must be 1-10 letters, numbers or hyphens") private String roomNumber;
 @NotNull @PastOrPresent private LocalDate admissionDate;
 @NotNull @DecimalMin(value="0.00") private BigDecimal totalFees;
 @NotNull @DecimalMin(value="0.00") private BigDecimal feesPaid;
 private BigDecimal pendingFees;
 public Integer getStudentId(){return studentId;} public void setStudentId(Integer v){studentId=v;}
 public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
 public String getRoomNumber(){return roomNumber;} public void setRoomNumber(String v){roomNumber=v;}
 public LocalDate getAdmissionDate(){return admissionDate;} public void setAdmissionDate(LocalDate v){admissionDate=v;}
 public BigDecimal getTotalFees(){return totalFees;} public void setTotalFees(BigDecimal v){totalFees=v;}
 public BigDecimal getFeesPaid(){return feesPaid;} public void setFeesPaid(BigDecimal v){feesPaid=v;}
 public BigDecimal getPendingFees(){return pendingFees;} public void setPendingFees(BigDecimal v){pendingFees=v;}
}
