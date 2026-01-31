package com.credentek.fantailpm.pojo;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class ProcessAlertRequest {
	public long m_alertID;
	public String m_bankID;
	public long m_applicationID;
	public String m_eventID;
	public Date m_eventRaisedTime;
	public Date m_alertRaisedTime;
	public Date m_alertProcessingTimeSms;
	public String m_alertStatusSms;
	public Date m_alertProcessingTimeEmail;
	public String m_alertStatusEmail;
	public String m_machineID;
	public String m_alertData;
	public String m_remarks;
	public String m_decMailFlg;// Add by Zeeshan 28-Mar-2016
	public String m_alertStatsMobileApi;

	public long getM_alertID() {
		return m_alertID;
	}

	public void setM_alertID(long m_alertID) {
		this.m_alertID = m_alertID;
	}

	public String getM_bankID() {
		return m_bankID;
	}

	public void setM_bankID(String m_bankID) {
		this.m_bankID = m_bankID;
	}

	public long getM_applicationID() {
		return m_applicationID;
	}

	public void setM_applicationID(long m_applicationID) {
		this.m_applicationID = m_applicationID;
	}

	public String getM_eventID() {
		return m_eventID;
	}

	public void setM_eventID(String m_eventID) {
		this.m_eventID = m_eventID;
	}

	public Date getM_eventRaisedTime() {
		return m_eventRaisedTime;
	}

	public void setM_eventRaisedTime(Date m_eventRaisedTime) {
		this.m_eventRaisedTime = m_eventRaisedTime;
	}

	public Date getM_alertRaisedTime() {
		return m_alertRaisedTime;
	}

	public void setM_alertRaisedTime(Date m_alertRaisedTime) {
		this.m_alertRaisedTime = m_alertRaisedTime;
	}

	public Date getM_alertProcessingTimeSms() {
		return m_alertProcessingTimeSms;
	}

	public void setM_alertProcessingTimeSms(Date m_alertProcessingTimeSms) {
		this.m_alertProcessingTimeSms = m_alertProcessingTimeSms;
	}

	public String getM_alertStatusSms() {
		return m_alertStatusSms;
	}

	public void setM_alertStatusSms(String m_alertStatusSms) {
		this.m_alertStatusSms = m_alertStatusSms;
	}

	public Date getM_alertProcessingTimeEmail() {
		return m_alertProcessingTimeEmail;
	}

	public void setM_alertProcessingTimeEmail(Date m_alertProcessingTimeEmail) {
		this.m_alertProcessingTimeEmail = m_alertProcessingTimeEmail;
	}

	public String getM_alertStatusEmail() {
		return m_alertStatusEmail;
	}

	public void setM_alertStatusEmail(String m_alertStatusEmail) {
		this.m_alertStatusEmail = m_alertStatusEmail;
	}

	public String getM_machineID() {
		return m_machineID;
	}

	public void setM_machineID(String m_machineID) {
		this.m_machineID = m_machineID;
	}

	public String getM_alertData() {
		return m_alertData;
	}

	public void setM_alertData(String m_alertData) {
		this.m_alertData = m_alertData;
	}

	public String getM_remarks() {
		return m_remarks;
	}

	public void setM_remarks(String m_remarks) {
		this.m_remarks = m_remarks;
	}

	public String getM_decMailFlg() {
		return m_decMailFlg;
	}

	public void setM_decMailFlg(String m_decMailFlg) {
		this.m_decMailFlg = m_decMailFlg;
	}

	public String getM_alertStatsMobileApi() {
		return m_alertStatsMobileApi;
	}

	public void setM_alertStatsMobileApi(String m_alertStatsMobileApi) {
		this.m_alertStatsMobileApi = m_alertStatsMobileApi;
	}

}
