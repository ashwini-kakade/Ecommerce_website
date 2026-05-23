
package com.restyleApp.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.restyleApp.entity.Donation;

public interface DonationDao extends JpaRepository<Donation, Long> { }