package com.restyleApp.service;
import com.restyleApp.entity.Donation;
import com.restyleApp.repository.DonationDao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DonationService {
    @Autowired
    private DonationDao donationDao;

    public Donation addDonation(Donation donation) {
        donation.setStatus("PENDING");
        return donationDao.save(donation);
    }

    public List<Donation> getAllDonations() {
        return donationDao.findAll();
    }

    public Donation updateStatus(Long id, String status) {
        Donation donation = donationDao.findById(id).orElse(null);
        if (donation != null) {
            donation.setStatus(status);
            return donationDao.save(donation);
        }
        return null;
    }
}