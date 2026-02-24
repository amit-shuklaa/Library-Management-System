package com.amit.Library.Management.System.repository;

import com.amit.Library.Management.System.entity.IssueRecord;
import com.amit.Library.Management.System.entity.IssueStatus;
import com.amit.Library.Management.System.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<IssueRecord, Long> {

    List<IssueRecord> findByUser(User user);

    List<IssueRecord> findByStatus(IssueStatus status);
}