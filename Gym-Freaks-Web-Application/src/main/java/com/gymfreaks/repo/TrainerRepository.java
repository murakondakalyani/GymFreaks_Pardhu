package com.gymfreaks.repo;
import com.gymfreaks.model.Trainer; import org.springframework.data.jpa.repository.JpaRepository;
public interface TrainerRepository extends JpaRepository<Trainer,Long> {}
