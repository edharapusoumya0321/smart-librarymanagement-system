package com.weIntern.smartlibrarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.weIntern.smartlibrarymanagement.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
    boolean existsByEmail(String email);
}
