package com.credentek.fantailpm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.credentek.fantailpm.hibernate.pojo.FTP_THREAD_AUDIT_TRAIL;

@Repository
public interface EmailSenderThreadAuditTrailRepository  extends JpaRepository<FTP_THREAD_AUDIT_TRAIL, Long>{

}
