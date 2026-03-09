
package com.example.rentvideo.repository;
import com.example.rentvideo.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental,Long>{
List<Rental> findByUserAndReturnedFalse(User user);
}
