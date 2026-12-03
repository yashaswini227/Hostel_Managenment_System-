package com.yashaswini.hostel.controller;
import com.yashaswini.hostel.dto.HostelStudentDTO;
import com.yashaswini.hostel.service.HostelService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/api/v1/hostel-students")
public class HostelStudentController {
 private final HostelService service;
 public HostelStudentController(HostelService service){this.service=service;}
 @PostMapping public ResponseEntity<HostelStudentDTO> create(@Valid @RequestBody HostelStudentDTO dto){
  HostelStudentDTO saved=service.create(dto); return ResponseEntity.created(URI.create("/api/v1/hostel-students/"+saved.getStudentId())).body(saved);
 }
 @GetMapping public List<HostelStudentDTO> all(){return service.findAll();}
 @GetMapping("/{id}") public HostelStudentDTO byId(@PathVariable Integer id){return service.findById(id);}
 @PutMapping("/{id}") public HostelStudentDTO update(@PathVariable Integer id,@Valid @RequestBody HostelStudentDTO dto){return service.update(id,dto);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Integer id){service.delete(id);return ResponseEntity.noContent().build();}
 @GetMapping("/reports/pending-fees") public List<HostelStudentDTO> pending(){return service.pendingFees();}
 @GetMapping("/reports/room") public List<HostelStudentDTO> room(@RequestParam String roomNo){return service.byRoom(roomNo);}
 @GetMapping("/reports/admissions") public List<HostelStudentDTO> admissions(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate start,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate end){return service.admissions(start,end);}
}
