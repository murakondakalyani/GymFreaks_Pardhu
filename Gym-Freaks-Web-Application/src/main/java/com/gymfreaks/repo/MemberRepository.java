package com.gymfreaks.repo;
import com.gymfreaks.model.Member; import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepository extends JpaRepository<Member,Long> {}
