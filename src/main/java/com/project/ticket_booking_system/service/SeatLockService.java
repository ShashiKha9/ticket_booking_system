package com.project.ticket_booking_system.service;
import com.project.ticket_booking_system.model.Seat;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.util.List;
import java.util.Set;

@Service
public class SeatLockService {

    private final RedisTemplate<String, String> redisTemplate;

    private final long LOCK_TTL = 10;

    public SeatLockService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    private String getKey(Long seatId, Long showId) {
        return "lock:" + showId + ":" + seatId;
    }

    //lock seats
    public void lockSeats(List<Seat> seats, Long showId, Long userId) {
        System.out.println("TTL = " + LOCK_TTL);

        for (Seat seat : seats) {
            System.out.println("Locking seat: " + seat.getSeatId());
            if (userId == null) {
                throw new RuntimeException("UserId cannot be null");
            }
            String key = getKey(seat.getSeatId(), showId);

            Boolean success = redisTemplate.opsForValue().setIfAbsent(key, String.valueOf(userId), Duration.ofMinutes(LOCK_TTL));

            if (Boolean.FALSE.equals(success)) {
                if (!isLockedByUser(seat.getSeatId(), showId, userId)) {
                    throw new RuntimeException("Seat locked by another user: " + seat.getSeatId());
                }
            }

        }
    }

    //unlock seats
    public void unlockSeats(List<Seat> seats, Long showId, Long userId) {

        for (Seat seat : seats) {
            String key = getKey(seat.getSeatId(), showId);
            String lockedBy = redisTemplate.opsForValue().get(key);

            if (lockedBy != null && lockedBy.equals(String.valueOf(userId))) {
                redisTemplate.delete(key);
            }
        }
    }

    // check lock
    public boolean isLocked(Long seatId, Long showId) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(getKey(seatId, showId)));

    }
    public boolean isLockedByUser(Long seatId, Long showId, Long userId) {

        String key = getKey(seatId, showId);

        Object lockedBy = redisTemplate.opsForValue().get(key);

        return lockedBy != null && lockedBy.equals(String.valueOf(userId));
    }
}
