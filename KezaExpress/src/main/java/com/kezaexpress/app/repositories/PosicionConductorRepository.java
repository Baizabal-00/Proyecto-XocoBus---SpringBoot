package com.kezaexpress.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kezaexpress.app.entities.PosicionConductor;

@Repository
public interface PosicionConductorRepository extends JpaRepository<PosicionConductor, Integer> {

}
