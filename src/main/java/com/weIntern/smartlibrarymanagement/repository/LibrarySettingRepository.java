package com.weIntern.smartlibrarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weIntern.smartlibrarymanagement.entity.LibrarySetting;

public interface LibrarySettingRepository
        extends JpaRepository<LibrarySetting, Long> {

}
