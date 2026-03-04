package com.telangana.scheme.repository;

import com.telangana.scheme.entity.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParentRepository
        extends JpaRepository<Parent, Long> {}
