
package com.example.rentvideo.service;
import com.example.rentvideo.entity.*;
import com.example.rentvideo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

private final RentalRepository rentalRepo;
private final VideoRepository videoRepo;
private final UserRepository userRepo;

public Rental rentVideo(Long videoId,String email){

User user=userRepo.findByEmail(email).orElseThrow();

List<Rental> active=rentalRepo.findByUserAndReturnedFalse(user);

if(active.size()>=2)
throw new RuntimeException("Maximum 2 rentals allowed");

Video video=videoRepo.findById(videoId).orElseThrow();

Rental r=new Rental();
r.setUser(user);
r.setVideo(video);
r.setRentedDate(LocalDate.now());

return rentalRepo.save(r);
}

}
