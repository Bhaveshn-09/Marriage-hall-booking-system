package com.example.marriagehall.service;

import com.example.marriagehall.dto.HallBookingDTO;
import com.example.marriagehall.entity.MarriageHallBooking;
import com.example.marriagehall.exception.DuplicateBookingException;
import com.example.marriagehall.exception.ResourceNotFoundException;
import com.example.marriagehall.repository.MarriageHallRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MarriageHallServiceImpl implements MarriageHallService {
    private final MarriageHallRepository repository;

    public MarriageHallServiceImpl(MarriageHallRepository repository) {
        this.repository = repository;
    }

    @Override
    public HallBookingDTO addBooking(HallBookingDTO dto) {
        checkConflict(dto, null);
        MarriageHallBooking entity = toEntity(dto);
        entity.setBookingStatus(normalizeStatus(dto.getBookingStatus()));
        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getAllBookings() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HallBookingDTO getBookingById(Integer id) {
        return toDto(findEntity(id));
    }

    @Override
    public HallBookingDTO updateBooking(Integer id, HallBookingDTO dto) {
        MarriageHallBooking existing = findEntity(id);
        checkConflict(dto, id);
        existing.setCustomerName(dto.getCustomerName());
        existing.setHallName(dto.getHallName());
        existing.setEventDate(dto.getEventDate());
        existing.setHallCapacity(dto.getHallCapacity());
        existing.setRentAmount(dto.getRentAmount());
        existing.setBookingStatus(normalizeStatus(dto.getBookingStatus()));
        return toDto(repository.save(existing));
    }

    @Override
    public void cancelBooking(Integer id) {
        MarriageHallBooking booking = findEntity(id);
        booking.setBookingStatus("CANCELLED");
        repository.save(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getBookingsByDateRange(LocalDate start, LocalDate end) {
        if (start.isAfter(end)) throw new IllegalArgumentException("Start date must be on or before end date");
        return repository.findByEventDateBetween(start, end).stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getBookingsByCapacity(Integer minCapacity) {
        return repository.findByHallCapacityGreaterThanEqual(minCapacity).stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getBookingsByStatus(String status) {
        return repository.findByBookingStatusIgnoreCase(status).stream().map(this::toDto).toList();
    }

    private MarriageHallBooking findEntity(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id));
    }

    private void checkConflict(HallBookingDTO dto, Integer currentId) {
        if ("CANCELLED".equalsIgnoreCase(dto.getBookingStatus())) return;
        boolean conflict = currentId == null
                ? repository.existsByHallNameIgnoreCaseAndEventDateAndBookingStatusNotIgnoreCase(
                    dto.getHallName(), dto.getEventDate(), "CANCELLED")
                : repository.existsByHallNameIgnoreCaseAndEventDateAndBookingStatusNotIgnoreCaseAndBookingIdNot(
                    dto.getHallName(), dto.getEventDate(), "CANCELLED", currentId);
        if (conflict) {
            throw new DuplicateBookingException("This hall is already booked for the selected date.");
        }
    }

    private String normalizeStatus(String status) {
        return status.trim().toUpperCase();
    }

    private MarriageHallBooking toEntity(HallBookingDTO dto) {
        MarriageHallBooking entity = new MarriageHallBooking();
        entity.setCustomerName(dto.getCustomerName().trim());
        entity.setHallName(dto.getHallName().trim());
        entity.setEventDate(dto.getEventDate());
        entity.setHallCapacity(dto.getHallCapacity());
        entity.setRentAmount(dto.getRentAmount());
        entity.setBookingStatus(normalizeStatus(dto.getBookingStatus()));
        return entity;
    }

    private HallBookingDTO toDto(MarriageHallBooking entity) {
        HallBookingDTO dto = new HallBookingDTO();
        dto.setBookingId(entity.getBookingId());
        dto.setCustomerName(entity.getCustomerName());
        dto.setHallName(entity.getHallName());
        dto.setEventDate(entity.getEventDate());
        dto.setHallCapacity(entity.getHallCapacity());
        dto.setRentAmount(entity.getRentAmount());
        dto.setBookingStatus(entity.getBookingStatus());
        return dto;
    }
}
