

package com.credentek.fantailpm.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OrchestratorBase {

	public int m_threadID;
	//protected GlobalDataArea m_gd = GlobalDataArea.getInstance();
	protected Status m_status ;
	protected QUEUE_DATA  p_record;
	protected String m_msg;
	protected Crypt m_crypt;
	final Logger log = LogManager.getLogger("OrchestratorBase");

	public OrchestratorBase()
	{
	}


	public Status Init(int p_threadID)
	{
		log.info("Thread id pass in it method "+ p_threadID);
		try {
			m_status=new Status();
			m_crypt = new Crypt();
			m_threadID = p_threadID;
			m_status.SetStatus(Constants.SUCCESS, "");
		} catch (Exception e) {
			log.error("Exception : ",e);
		} catch (Throwable e) {
			log.error("Throwable : ",e);
		}
		return m_status;
	}
	public Status BOJ()
	{
		log.info("BOJ CALLED");
		return m_status;
	}

	/**
	  Status * OrchestratorBase::EOJ()
	  @param [in]   :
	  @param [out]  :
	  @return       :
	  @definition   : 
	 */
	public Status EOJ()
	{
		log.info("inside OrchestratorBase class EOJ() method");
		return m_status;
	}

	public Status Process(QUEUE_DATA  p_record)
	{
		log.info("inside OrchestratorBase class Process() method");
		m_status = new Status();
		m_status.SetStatus(Constants.SUCCESS, "");
		return m_status;
	}

	public Status InitExt()
	{
		return m_status;
	}

}
