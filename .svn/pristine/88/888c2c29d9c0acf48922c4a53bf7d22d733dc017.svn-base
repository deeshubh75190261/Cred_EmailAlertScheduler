package com.credentek.fantailpm.pojo;

import org.springframework.stereotype.Component;

@Component
public class ProcessingStatus {
	
	public long m_chunkSize;
	public long m_sourceByteXmit;
	public long m_sourceThreadID;
	public long m_destByteRecv;
	public long m_destThreadID;
	public long m_requestID;
	public long m_chunkNo;

	public double m_sourceChunkPercentage;
	public double m_destChunkPercentage;

	public   String m_chunkCutStartTime;
	public String m_chunkCutEndTime;
	public	String m_chunkXmitStartTime;
	public String m_chunkXmitEndTime;
	public String m_chunkXmitConfirmTime;
	public String m_chunkMergeStartTime;
	public String m_chunkMergeEndTime;
	public String   m_md5 ;
	public String   m_remark ;
	public String   m_srcErrorCD ;
	public String   m_destErrorCD ;
	public 	String m_sourceTimeCutStTime ;
	public 	String m_sourceTimeCutEndTime ;
	public String m_sourceTimeXmitStTime ;
	public String m_sourceTimeXmitEndTime ;
	public String m_sourceTransferType;
	public String m_destTimeRecStTime ;
	public String m_destTimeRecEndTime ;
	public String m_destTimeMergeStTime ;
	public String m_destTimeMergeEndTime ;
	public String m_destTransferType;
	public String m_sourceChunkStatus;
	public String m_destChunkStatus;
	public boolean m_cancelXmission;
	public boolean m_processingError;
	
	public int    m_threadID;
	public int    m_statusVal;
	public     String   m_transferType;
	public String   m_statusUpdtoMgr;
	public String   m_chunkStatus;
	public String   m_xferMode;
	public String   m_encryptFile;
	public String   m_channelEncryptFlg;
	public long   m_retryCount;
        
	public    long   m_totalNoOfChunks;
	public long   m_NoOfByteXmit;
	public long   m_totalFileSize;
	public long   m_zipFileSize; // compressed size;
	public double m_noOfPercentage;
        
	
	public void Init()
	{
		m_requestID = -1; // Pravin moved it to first thing so that no other process occupy this slot.
		m_threadID = -1;
	    m_statusVal = 0;
	    m_transferType = "";
	    m_statusUpdtoMgr = "";
	    m_chunkStatus = "";
	    m_xferMode = "";
	    m_encryptFile = "";
	    m_retryCount = -1;
	    m_chunkNo = -1;
	    m_chunkSize = -1;
	    m_totalNoOfChunks = -1;
	    m_NoOfByteXmit = -1;
	    m_totalFileSize = 0;
	    m_zipFileSize = 0; // compressed size;
	    m_noOfPercentage = 0.0;
	    m_chunkCutStartTime = "00:00:00";
	    m_chunkCutEndTime = "00:00:00";
	    m_chunkXmitStartTime = "00:00:00";
	    m_chunkXmitEndTime = "00:00:00";
	    m_chunkXmitConfirmTime = "00:00:00";
	    m_chunkMergeStartTime = "00:00:00";
	    m_chunkMergeEndTime = "00:00:00";
	    m_md5 = "";
	    m_remark = "";
	    m_srcErrorCD = "";
	    m_destErrorCD = "";
	    m_cancelXmission=false;
	    m_processingError=false;
		m_channelEncryptFlg="";
	}
	

}
