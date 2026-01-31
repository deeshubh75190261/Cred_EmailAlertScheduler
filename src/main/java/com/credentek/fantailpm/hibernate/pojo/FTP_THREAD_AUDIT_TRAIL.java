package com.credentek.fantailpm.hibernate.pojo;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "FTP_THREAD_AUDIT_TRAIL")
public class FTP_THREAD_AUDIT_TRAIL {

	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "my_entity_sequence")
    @SequenceGenerator(name = "my_entity_sequence", sequenceName = "FTP_THREAD_AUDIT_TRAIL_SEQ", allocationSize = 1)
    
    private Long id;
	
	@Column(name = "THREAD_ID")
    private Long threadId;

    @Column(name = "THREAD_NAME")
    private String threadName;

    @Column(name = "REQUEST_ID")
    private String requestId;

    @Column(name = "START_TIME")
    private Date startTime;

    @Column(name = "END_TIME")
    private Date endTime;

    @Column(name = "SERVICE_NAME")
    private String serviceName;


    public FTP_THREAD_AUDIT_TRAIL() {
    }

    public FTP_THREAD_AUDIT_TRAIL(String threadName, String requestId, Date startTime, Date endTime, String serviceName) {
        this.threadName = threadName;
        this.requestId = requestId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.serviceName = serviceName;
    }

    // Getter and Setter methods

    public Long getThreadId() {
        return threadId;
    }

    public void setThreadId(Long threadId) {
        this.threadId = threadId;
    }

    public String getThreadName() {
        return threadName;
    }

    public void setThreadName(String threadName) {
        this.threadName = threadName;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
    
    
}
