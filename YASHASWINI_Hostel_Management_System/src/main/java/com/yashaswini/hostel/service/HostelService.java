package com.yashaswini.hostel.service;
import com.yashaswini.hostel.dto.HostelStudentDTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
public interface HostelService {
 HostelStudentDTO create(HostelStudentDTO dto);
 List<HostelStudentDTO> findAll();
 HostelStudentDTO findById(Integer id);
 HostelStudentDTO update(Integer id, HostelStudentDTO dto);
 void delete(Integer id);
 List<HostelStudentDTO> pendingFees();
 List<HostelStudentDTO> byRoom(String roomNo);
 List<HostelStudentDTO> admissions(LocalDate start, LocalDate end);
}
