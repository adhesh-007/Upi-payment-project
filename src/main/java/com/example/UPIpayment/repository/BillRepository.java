package com.example.UPIpayment.repository;

import com.example.UPIpayment.model.Bill;
import com.example.UPIpayment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {
    List<Bill> findByUser(User user);
    List<Bill> findByUserAndStatus(User user, String status);
}
