package com.tekPyramid.BookMyDoctor.repository;

import com.tekPyramid.BookMyDoctor.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
}
