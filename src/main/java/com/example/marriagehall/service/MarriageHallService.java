package com.example.marriagehall.service;

import com.example.marriagehall.dto.HallBookingDTO;
import java.time.LocalDate;
import java.util.List;

public interface MarriageHallService {
    HallBookingDTO addBooking(HallBookingDTO dto);
    List<HallBookingDTO> getAllBookings();
    HallBookingDTO getBookingById(Integer id);
    HallBookingDTO updateBooking(Integer id, HallBookingDTO dto);
    void cancelBooking(Integer id);
    List<HallBookingDTO> getBookingsByDateRange(LocalDate start, LocalDate end);
    List<HallBookingDTO> getBookingsByCapacity(Integer minCapacity);
    List<HallBookingDTO> getBookingsByStatus(String status);
}
