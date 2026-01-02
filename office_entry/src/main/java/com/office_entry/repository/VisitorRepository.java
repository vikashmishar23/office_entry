package com.office_entry.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.office_entry.entity.Visitor;

public interface VisitorRepository extends JpaRepository<Visitor, Long> {

}
