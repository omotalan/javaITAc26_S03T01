package cat.itacademy.solid.d.repository;

import cat.itacademy.solid.d.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    public Booking save(Booking booking);
    public Optional<Booking> findById(Long id);
    public List<Booking> findAllOrderedByStart();
}
