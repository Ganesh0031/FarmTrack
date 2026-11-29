package com.example.framtrack.repository;

import com.example.framtrack.entity.Farm;
import org.springframework.data.jpa.repository.JpaRepository;



public interface FarmRepository  extends JpaRepository<Farm,Long> {

}
