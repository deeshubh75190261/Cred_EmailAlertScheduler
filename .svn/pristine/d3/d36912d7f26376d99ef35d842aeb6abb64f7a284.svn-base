
package com.credentek.fantailpm.common;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;


@Component
public class Utils {
	private final static Logger log = LogManager.getLogger("Utils");
	private static String dateFormat = "yyyyMMdd HH:mm:ss";
	public static Date getDateFromString(String inputFormat, String inputDate) {

		Date outDate = null;

		DateFormat sdf=new SimpleDateFormat("yyyyMMdd HH:mm:ss");

		if (!inputFormat.trim().equals("") && !inputDate.trim().equals("")) {
			sdf = new SimpleDateFormat(inputFormat);

			try {
				outDate = sdf.parse(inputDate);
			} catch (ParseException e) {
				log.error("ParseException :"+e);
			} catch (Exception e) {
				log.error("Exception :",e);
			} catch (Throwable e) {
				log.error("Throwable:",e);
			} 
		}

		return outDate;
	}

	public static String formatDate(Date inputDate) {
		try {
			if(inputDate == null)
				return "";

			SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
			String outDate = "";
			outDate = sdf.format(inputDate);
			return outDate;
		} catch (Exception e) {
			log.error("Exception :",e);
			return "";
		} catch (Throwable e) {
			log.error("Throwable:",e);
			return "";
		}
	}

	public static Date GetDateTime(String inputDate, String inputTime) {
		try {
			if(inputDate == null)
				return null;

			DateFormat dateFormatter=null;

			if(inputDate.contains("-")) {
				dateFormatter=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			}else if(inputDate.contains("/")) {
				dateFormatter=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			} else {
				dateFormatter=new SimpleDateFormat("yyyyMMdd HH:mm:ss");
			}

			Date outDate = null;
			String tempDate="";
			if(!inputTime.contains(":")) {
				inputTime=" 00:00:00";
			}
			tempDate=inputDate+" "+inputTime;
			outDate=dateFormatter.parse(tempDate);
			return outDate;
		} catch (Exception e) {
			log.error("Exception : ", e);
			return null;
		} catch (Throwable th) {
			log.error("Throwable : ", th);
			return null;
		}
	}

	public static Date parseDate(String inputDate, String inputFormat) {
		try {
			if(inputDate == null || "".equals(inputDate))
				return null;

			DateFormat dateFormatter = new SimpleDateFormat(inputFormat);
			Date outDate = null;
			outDate = dateFormatter.parse(inputDate);
			return outDate;
		} catch (Exception e) {
			log.error("Exception : ", e);
			return null;
		} catch (Throwable th) {
			log.error("Throwable : ", th);
			return null;
		}

	}

	public static long GetTimeDiff(String p_startExeTime,String p_endExeTime)
	{

		Date first =null;
		Date Second=null;
		long diff=0;
		SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
		try {
			first = format.parse(p_startExeTime);
			Second  = format.parse(p_endExeTime);
			diff=Second.getTime()-first.getTime();
		} catch (ParseException e) {
			log.error("Exception : ", e);
			diff=0;
		} catch (Exception e) {
			log.error("Exception : ", e);
			return 0;
		} catch (Throwable th) {
			log.error("Throwable : ", th);
			return 0;
		}
		return diff;
	}


	public static String formatDate(Date inputDate, String outputFormat) {
		try {
			if(inputDate == null)
				return "";

			DateFormat dateFormatter = new SimpleDateFormat(outputFormat);
			String outDate = "";
			outDate = dateFormatter.format(inputDate);
			return outDate;
		} catch (Exception e) {
			log.error("Exception : ", e);
			return null;
		} catch (Throwable th) {
			log.error("Throwable : ", th);
			return null;
		}
	}

	public static String formatDate(String inputFormat, String inputDate) {

		SimpleDateFormat sdf = new SimpleDateFormat(inputFormat);

		String outDate = "";
		Date date;

		if (!inputDate.trim().equals("")) {
			try {
				date = sdf.parse(inputDate);

				outDate = sdf.format(date);
			} catch (ParseException e) {
				log.error("ParseException :", e);
			} catch (Exception e) {
				log.error("Exception : ", e);
			} catch (Throwable th) {
				log.error("Throwable : ", th);
			}
		}
		return outDate;
	}


	public static Date toDate(String inputDate, String inputTime,String dateFormat) {

		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		Date outDate=null;
		String fullDate="";
		try {

			if("".equals(inputDate)) {
				return null;
			}

			if("".equals(inputTime) || "null".equals(inputTime)) {
				inputTime="00:00:00";
			}
			fullDate=inputDate+" "+inputTime;

			outDate=sdf.parse(fullDate);

		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}

		return outDate;
	}


	public static String convertDateFormats(String inputDate, String inputFormat, String outputFormat) {

		SimpleDateFormat sdfInput = new SimpleDateFormat(inputFormat);
		if(outputFormat.equalsIgnoreCase("HH:mm")){
			sdfInput.setTimeZone(TimeZone.getTimeZone("Kolkata"));
		}
		SimpleDateFormat sdfOutput = new SimpleDateFormat(outputFormat);
		Date date;
		String outDate = "";

		if (!inputDate.trim().equals("")) {
			try {
				date = sdfInput.parse(inputDate);
				outDate = sdfOutput.format(date);
			} catch (ParseException e) {
				log.error("ParseException :"+e);
			} catch (Exception e) {
				log.error("Exception : ", e);
			} catch (Throwable th) {
				log.error("Throwable : ", th);
			}
		}

		return outDate;
	}

	public static long getDiffDays(String date1, String date2, String inputDateFormat) {

		if ("".equals(date2)) {
			date2 = "31-Mar-2012";
		}
		try {
			date1 = convertDateFormats(date1, inputDateFormat, "dd-MM-yy");
			date2 = convertDateFormats(date2, inputDateFormat, "dd-MM-yy");

			Calendar calendar1 = Calendar.getInstance();
			Calendar calendar2 = Calendar.getInstance();

			calendar1.set(Integer.parseInt(date1.split("-")[2]), Integer.parseInt(date1.split("-")[1]), Integer.parseInt(date1.split("-")[0]));
			calendar2.set(Integer.parseInt(date2.split("-")[2]), Integer.parseInt(date2.split("-")[1]), Integer.parseInt(date2.split("-")[0]));
			long milliseconds1 = calendar1.getTimeInMillis();
			long milliseconds2 = calendar2.getTimeInMillis();
			long diff = milliseconds2 - milliseconds1;

			long diffDays = diff / (24 * 60 * 60 * 1000);

			return diffDays;
		} catch (Exception e) {
			log.error("Exception : ", e);
			return 0;
		} catch (Throwable th) {
			log.error("Throwable : ", th);
			return 0;
		}
	}

	public static void sortStringBubble( String  x [ ] )
	{
		int j;
		boolean flag = true;  // will determine when the sort is finished
		String temp;

		while ( flag )
		{
			flag = false;
			for ( j = 0;  j < x.length - 1;  j++ )
			{
				if ( x [ j ].compareToIgnoreCase( x [ j+1 ] ) > 0 )
				{                                             // ascending sort
					temp = x [ j ];
					x [ j ] = x [ j+1];     // swapping
					x [ j+1] = temp;
					flag = true;
				}
			}
		}
	} 

	@SuppressWarnings({"rawtypes","unchecked"})
	public static Map sortByComparator(Map unsortMap) {

		List list = new LinkedList(unsortMap.entrySet());

		//sort list based on comparator
		Collections.sort(list, new Comparator() {
			public int compare(Object o1, Object o2) {
				return ((Comparable) ((Map.Entry) (o1)).getValue())
						.compareTo(((Map.Entry) (o2)).getValue());
			}
		});

		//put sorted list into map again
		Map sortedMap = new LinkedHashMap();
		for (Iterator it = list.iterator(); it.hasNext();) {
			Map.Entry entry = (Map.Entry)it.next();
			sortedMap.put(entry.getKey(), entry.getValue());
		}
		return sortedMap;
	}


	public static String encryptText(String key, String value)
	{
		StringBuffer result = new StringBuffer();

		int ascii = 0;		

		int a;
		int b;
		try
		{
			for(int i=0; i < value.length(); ++i)
			{				
				a = Integer.parseInt(String.valueOf(key.charAt(i % key.length())));
				b =  (int)value.charAt(i);
				ascii =  a ^ b ;
				result.append((char) ascii);			
			}
		} catch (Exception e) {
			log.error("Exception : ", e);
			result.append("ERROR");
		} catch (Throwable th) {
			log.error("Throwable : ", th);
			result.append("ERROR");
		}
		return result.toString();
	}

	// Encrypt the text String with key value
	public static String encrypt(String pKey, String text) {
		String stext = rightPad(text, 16, (char) 0);
		String skey = rightPad(pKey, 16, (char) 0);
		String encryptedText = "";
		String temp = "";
		String temp1 = "";

		int i = 0, j = 0, t = 0, a = 0, b = 0;

		for (; j < 16; j++) {
			i = asciiVal(stext.substring(j, j + 1))
					+ asciiVal(skey.substring(j, j + 1)); // combination of
			// ascii value of
			// encrypted char &
			// key char
			i = i % 126;
			temp = temp + (char) i;
		}

		for (i = 0; i < 16; i++) {
			t = asciiVal(temp.substring(i, i + 1));
			a = t % 16;
			b = (t - a) / 16;
			if (b < 10) {
				temp1 = String.valueOf((char) (b + 48));
			} else {
				temp1 = String.valueOf((char) (b - 10 + 65));

			}
			if (a < 10) {
				temp1 = temp1 + (char) (a + 48);
			} else {
				temp1 = temp1 + (char) (a - 10 + 65);
			}
			encryptedText = encryptedText + temp1;
		}
		return encryptedText;
	}

	// Right padding with padchar upto size
	private static String rightPad(String str, int size, char padChar) {
		if (str == null) {
			return null;
		}
		int pads = size - str.length();
		if (pads <= 0) {
			return str; // returns original String when possible
		}
		if (pads > size) {
			return rightPad(str, size, padChar);
		}
		return str.concat(padding(pads, padChar));
	}

	// repetation of padchar
	private static String padding(int repeat, char padChar)
			throws IndexOutOfBoundsException {
		if (repeat < 0) {
			throw new IndexOutOfBoundsException(
					"Cannot pad a negative amount: " + repeat);
		}
		final char[] buf = new char[repeat];
		for (int i = 0; i < buf.length; i++) {
			buf[i] = padChar;
		}
		return new String(buf);
	}

	// ascii value of string
	private static int asciiVal(String str) {
		int s = 0;
		for (int i = 0; i < str.length(); ++i) {
			char c = str.charAt(i);
			s = (int) c;
			// logger.info("ascii val"+s+"char: "+c);
		}
		return s;
	}
	public static String decryptText(String key, String value)
	{
		StringBuffer result = new StringBuffer();

		int ascii = 0;

		int a;
		int b;

		for(int i=0; i < value.length(); ++i)
		{				
			a = Integer.parseInt(String.valueOf(key.charAt(i % key.length())));
			b =  (int)value.charAt(i);

			ascii =  a ^ b ;

			result.append((char) ascii);			
		}

		return result.toString();
	}

	public static String safeString(String string) {

		if(string!=null && !"null".equals(string))
		{
			return string;
		}else {
			return "";
		}

	}

	public static long safeLong(Object obj) {

		if(obj != null )
		{
			return Long.parseLong(String.valueOf(obj));
		}else {
			return 0;
		}

	}
	public static double safeDouble(Object obj) {

		if(obj != null )
		{
			return Double.parseDouble(String.valueOf(obj));
		}else {
			return 0;
		}

	}
	public static Date nextYearDate() {

		Date nextYearDate=null;
		try {
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, 1); // to get previous year add -1
			nextYearDate = cal.getTime();
		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}
		return  nextYearDate;
	}

	public static Date AddDay(Date date, int p_numberOfDays) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.HOUR_OF_DAY, 24*p_numberOfDays);
			date=calendar.getTime();
		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}
		return date;
	}


	public static Date AddMinutes(Date date, int numberOfMinute) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.MINUTE, numberOfMinute);
			date=calendar.getTime();

		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}

		return date;
	}


	public static Date AddHours(Date date, int numberOfHours) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.HOUR, numberOfHours);
			date=calendar.getTime();


		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}
		return date;
	}


	public static Date AddMonths(Date date, int numberOfMonths) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.MONTH, numberOfMonths);
			date=calendar.getTime();
		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}

		return date;
	}


	public static Date AddYears(Date date, int numberOfYears) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.YEAR, numberOfYears);
			date=calendar.getTime();
		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}

		return date;
	}

	public static Date toDate(String p_inputFormat, String p_inputDateTime) {
		SimpleDateFormat sdf = new SimpleDateFormat(p_inputFormat);
		Date outDate=null;

		if("".equals(p_inputDateTime)) {
			return null;
		}

		try {
			outDate=sdf.parse(p_inputDateTime);
		} catch (Exception e) {
			log.error("Exception : ", e);
		} catch (Throwable th) {
			log.error("Throwable : ", th);
		}
		return outDate;
	}

//	public static void setResponseHeaders(HttpServletResponse httpResponse){
//
//		HttpServletRequest httpRequest = (HttpServletRequest) ActionContext.getContext().get(ServletActionContext.HTTP_REQUEST);
//		String sessionid = httpRequest.getSession().getId();
//		String contextPath = httpRequest.getContextPath();
//		String serverName = httpRequest.getServerName();
//		String secure = "";
//		if (httpRequest.isSecure()) {
//			secure = "; Secure"; 
//		}
//		if(httpResponse != null)
//		{
//			//response.setHeader("SET-COOKIE", "SameSite="+"strict"+ "; JSESSIONID=" + sessionid+ "; Path="+contextPath+"; Domain="+ serverName + "; HttpOnly" + secure);
//			httpResponse.setHeader("Cache-control", "no-cache, no-store,must-revalidate");
//			httpResponse.setHeader("Pragma", "no-cache");
//			httpResponse.setHeader("X-UA-Compatible", "IE=edge,chrome=1");
//			httpResponse.setHeader("X-Frame-Options","SAMEORIGIN");
//			httpResponse.setHeader("X-XSS-Protection","1;mode=block");
//			httpResponse.setHeader("X-Content-Type-Options"," nosniff");
//			httpResponse.setHeader("Strict-Transport-Security", "max-age=31536000; includeSubDomains");
//			httpResponse.setHeader("Expires", "-1");
//			httpResponse.setHeader("SET-COOKIE", "SameSite="+"strict"+ "; JSESSIONID=" + sessionid+ "; Path="+contextPath+"; Domain="+ serverName + "; HttpOnly" + secure);
//		}
//
//	}
}