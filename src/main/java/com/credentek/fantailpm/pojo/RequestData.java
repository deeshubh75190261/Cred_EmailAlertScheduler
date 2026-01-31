package com.credentek.fantailpm.pojo;


import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class RequestData {

	public long m_instrID;
	long m_ID;
	public long m_requestID;
	public long m_frequencyValue;
	public long m_minDestDiskSpace ;
	public long m_chunkSize ;
	public long m_lastRequestNo;
	public long m_fileSize ;
	long m_parameterSrNo;
	public long m_totalChunksRequired ;
	public long m_maxThreads ;
	public long m_chunkRetryCount ;
	public long m_fileRetryCount ;
	public long m_minNetworkBandwidth ;
	public long m_timeoutPeriod;
	public long m_reqRetriedCnt;
	public long m_ftpDestCanID;
	public long m_preScriptTimeOut;
	public long m_cmdTimeOut;
	//Added by Akash on 23-May-2013 for file transfer api development through front end.
	public  long m_originalRequestID;
	public	Date m_occassionDT;
	public	String m_authorCD;
	public String m_key;
	public String m_occassionName;
	public String m_parameterValue;
	public String m_parameterName;
	public	String m_fileTrfFailAlertTo  ;
	public	String m_resourceFailAlertTo ;
	public	String m_fileTrfSuccessAlertTo ;
	public	String m_transferTimeoutAlertTo ;
	public	String m_fileOptionValue ;
	public String m_sourceFolder;
	public String m_destFolder ;
	public String m_destFileName="";
	public String m_sourceFileName ;
	public String m_sourceMachineName ;
	public String m_destMachineName ;
	public String m_sourceIPAddress ;   
	public String m_destIPAddress ;
	public Date m_startDate ;
	public String  m_startTime  ;
	public String m_specificEndDate ;
	public Date m_endDate ;
	public String m_nextExeDate ;
	public String m_nextExeTime ;
	public String m_currSystemDate ;
	public String m_currSystemTime ;
	public String m_fileRetryFailAlertTo ;

	//Added by Zeeshan on 16-March-2016 for Encryption at Rest
	public String m_encRestPublickey ;  
	public String m_encRestPrivatekey ;  
	public String m_encRestPassphrase ;  
	public   String m_encType ;
	public String m_prescriptChecksum ;  
	public String m_postscriptChecksum ; 
	//End Of Adding by Zeeshan 

	public	String m_outDate ;
	public String m_outTime ;

	public String m_makerCD ;
	public String m_preScript ;   //Added by Atin on 20Nov2013 as suggested by Vagesh Sir for preScript, postScript
	public String m_postScript ;  //Added by Atin on 20Nov2013 as suggested by Vagesh Sir for preScript, postScript
	public String m_preScriptResponse ; //Added by Atin on 20Nov2013 as suggested by Vagesh Sir for preScript, postScript
	public 	String m_bankID ; //Added by Atin on 20Nov2013 as suggested by Vagesh Sir for preScript, postScript
	public 	String m_transferOption ;
	public String m_frequencyType ;

	public String m_fileOption;
	public String m_transferOnHoliday ;
	public String m_initialResourceCheck ;
	public String m_transferType;
	public String m_encryptFile ;
	public String m_generateAlert ;
	public String m_resourceChkFailAlert ;
	public String m_fileTransferFailAlert ;
	public String m_emptyFileTrfFlag;
	public String m_transferTimeoutAlert ;
	public String m_fileTransferSuccessAlert ;
	public String m_emptyFileTrfAllowed ;
	public String m_delFileOnSuccess;
	public String m_workInProcess;
	public String m_includeSubDirectories;
	public String m_fileOverWriteFlag; 
	public String m_fileRetryFailAlert;
	public String m_status;
	public String m_retryOption ;//Added by Akash on 23-May-2013 for file transfer api development through front end.
	public String m_retryInProgress ;//Added by Akash on 23-May-2013 for file transfer api development through front end.
	public String m_preScriptExecutionStatus; //Added by Atin on 20Nov2013 as suggested by Vagesh Sir for preScript, postScript
	public String m_preScriptFlg;
	public String m_postScriptFlg;

	//Added By Zeeshan on 16-March-2016
	public   String m_encryptatRestflag;
	public   String m_decryptatRestflag;
	//End of by Zeeshan 

	public String m_startExecutionTime;
	public String m_endExecutionTime ;
	public String m_destAgentVersion;

	public String m_ipAddress;
	public  String m_dmzIpAddress ;
	public long m_requestPort;
	public long m_sftpPort;
	public  String m_encryptedKey ;
	public  String m_sendFileName ;
	public  String m_sendDirName ;
	public String m_recvFileName ;
	public String m_recvDirName ;
	public String m_recvAgentID ;
	public String m_recvAgentName ;  //Added By Manasi(10-Aug-2012)
	public  String m_sendEncryptKey ;
	public  String m_recvEncryptKey ;

	public String m_userName ;
	public String m_password ;

	public String m_srcAgentVersion ;

	public String m_accessUserName ;
	public  String m_fileDestIpAdd ;
	public  String m_macAddress ;
	public String m_fileFormat ;
	public String m_fromDate ;
	public  String m_toDate ;
	public  long m_totalFileSize; // total size of uncompressed data
	public  long m_zipFileSize; // compressed size

	public   long m_bytesToBeAllocated;
	public   long m_chunksAlreadyAssigned;
	public   String m_xferMode;

	public String m_fileProtectedMode;

	public  long m_retryCount;
	public    long m_socketID;
	public int m_threadID;
	public  String m_channelEncryptFlg;
	public String m_encResType ;
	public String l_postScript;

	public String m_postscriptCheckSum  ;
	public String m_fileSigned ;
	public String m_encResTypeAlgo;
	public String m_encXferTypeAlgo ;
	public String m_postScriptId; //Added by Parveen for Maintain Script Id
	public String m_scheduleType;//Added by PArveen to differentiate Schedule-Type(Internal/External)
	public String m_scheduleName;//Added by Parveen for Multiple type  activity Handle
	public long m_parentId;//Added by Parveen to manage activities 
	public String m_parentActivityType;
	public String m_parentExecutionType;
	
	//Added by Ashutosh on 31-oct-2020 to maintain the sftp user credentials for for same client
	public String m_sftpUserID;
	public String m_sftpPassword;
	public String m_sftpKey;
	public String m_sftpFlag;
	public String m_sftpType;
	public String m_sftpProtocol;
    public String m_growingFileTime;
    public String m_zeroByteAllow;
    public String m_fileCompression;
    public String m_bkpDirSrc;
    public String m_bkpDirDes;
    

}
