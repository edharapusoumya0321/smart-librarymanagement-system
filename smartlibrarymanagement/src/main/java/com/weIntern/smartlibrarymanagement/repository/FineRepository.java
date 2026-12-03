package com.weIntern.smartlibrarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.weIntern.smartlibrarymanagement.entity.Fine;

public interface FineRepository extends JpaRepository<Fine, Long> {
}
