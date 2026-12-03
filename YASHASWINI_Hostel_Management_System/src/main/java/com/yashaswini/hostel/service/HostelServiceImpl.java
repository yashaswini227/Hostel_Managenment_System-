package com.yashaswini.hostel.service;
import com.yashaswini.hostel.dto.HostelStudentDTO;
import com.yashaswini.hostel.entity.HostelStudent;
import com.yashaswini.hostel.repository.HostelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
public class HostelServiceImpl implements HostelService {
 private final HostelRepository repository;
 public HostelServiceImpl(HostelRepository repository){this.repository=repository;}
 private HostelStudentDTO toDto(HostelStudent e){
  HostelStudentDTO d=new HostelStudentDTO(); d.setStudentId(e.getStudentId()); d.setStudentName(e.getStudentName());
  d.setRoomNumber(e.getRoomNumber()); d.setAdmissionDate(e.getAdmissionDate()); d.setTotalFees(e.getTotalFees());
  d.setFeesPaid(e.getFeesPaid()); d.setPendingFees(e.getPendingFees()); return d;
 }
 private HostelStudent fromDto(HostelStudentDTO d, HostelStudent e){
  if(d.getFeesPaid().compareTo(d.getTotalFees())>0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Fees paid cannot exceed total fees");
  e.setStudentName(d.getStudentName().trim()); e.setRoomNumber(d.getRoomNumber().trim().toUpperCase());
  e.setAdmissionDate(d.getAdmissionDate()); e.setTotalFees(d.getTotalFees()); e.setFeesPaid(d.getFeesPaid());
  e.setPendingFees(d.getTotalFees().subtract(d.getFeesPaid())); return e;
 }
 private List<HostelStudentDTO> convert(List<HostelStudent> rows){return rows.stream().map(this::toDto).collect(Collectors.toList());}
 public HostelStudentDTO create(HostelStudentDTO d){return toDto(repository.save(fromDto(d,new HostelStudent())));}
 @Transactional(readOnly=true) public List<HostelStudentDTO> findAll(){return convert(repository.findAll());}
 @Transactional(readOnly=true) public HostelStudentDTO findById(Integer id){return toDto(repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Hostel student "+id+" not found")));}
 public HostelStudentDTO update(Integer id, HostelStudentDTO d){HostelStudent e=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Hostel student "+id+" not found")); return toDto(repository.save(fromDto(d,e)));}
 public void delete(Integer id){if(!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Hostel student "+id+" not found"); repository.deleteById(id);}
 @Transactional(readOnly=true) public List<HostelStudentDTO> pendingFees(){return convert(repository.findByPendingFeesGreaterThan(BigDecimal.ZERO));}
 @Transactional(readOnly=true) public List<HostelStudentDTO> byRoom(String roomNo){return convert(repository.findByRoomNumber(roomNo.trim().toUpperCase()));}
 @Transactional(readOnly=true) public List<HostelStudentDTO> admissions(LocalDate start,LocalDate end){if(start.isAfter(end)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"start must be on or before end"); return convert(repository.findByAdmissionDateBetween(start,end));}
}
