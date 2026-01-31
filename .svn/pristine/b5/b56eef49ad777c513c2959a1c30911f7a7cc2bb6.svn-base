package com.credentek.fantailpm.core;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Formatter;
import java.util.Random;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.lowagie.text.pdf.codec.Base64;

import net.oauth.signature.pem.PEMReader;
import net.oauth.signature.pem.PKCS1EncodedKeySpec;

//@Component
public class Crypt {

	private long m_threadID;

	//private GlobalDataArea m_gd = GlobalDataArea.getInstance();

	final static Logger log = LogManager.getLogger("Crypt");
	char[] m_key;
	char[] m_iv;
	Status status;

	Cipher m_rsaCipher = null;
	Cipher m_rsaECBCipher = null;
	Cipher m_aesCipher = null;

	static final String AB = "q>e9&t!U)*PZ25~!";
	static Random rnd = new Random();
	public PrivateKey m_privateKey;

	public String GeneratePassPhrase(long p_passPhraseLen, long reqID, String path) {
		String p_passPhrase = "";
		p_passPhrase = randomPassPhrase();
		return p_passPhrase;
	}

	public String randomPassPhrase() {
		StringBuilder sb = new StringBuilder(16);
		for (int i = 0; i < 16; i++)
			sb.append(AB.charAt(rnd.nextInt(AB.length())));
		return sb.toString();
	}

	public String randomString() {
		Random rand = new Random();
		StringBuilder sb = new StringBuilder(16);
		while (sb.toString().length() < 16) {
			String str = rand.nextInt(9) + "" + rand.nextInt(9) + "" + rand.nextInt(9);
			sb.append(str);
			sb.append("0");
		}

		return sb.toString();
	}

	public String aesrandom() {
		Random rand = new Random();
		StringBuilder sb = new StringBuilder(16);
		while (sb.toString().length() < 16) {
			String str = rand.nextInt(9) + "" + rand.nextInt(9) + "" + rand.nextInt(9);
			sb.append(str);
			sb.append("0");
		}
		return sb.toString();
	}

	public String EncryptPassPhrase(String p_passPhrase, String dbPublicKey) {
		try {
			X509EncodedKeySpec spec = new X509EncodedKeySpec(Base64.decode(dbPublicKey));
			KeyFactory kf = KeyFactory.getInstance("RSA");

			PublicKey pubKey = kf.generatePublic(spec);
			Cipher cipher = Cipher.getInstance("RSA");
			cipher.init(Cipher.ENCRYPT_MODE, pubKey);
			byte encString[] = cipher.doFinal(p_passPhrase.getBytes());
			return stringToHex(encString);
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
			return "ERROR";
		} catch (InvalidKeySpecException e) {
			log.error("TID[" + m_threadID + "]: InvalidKeySpecException ", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
			return "ERROR";
		} catch (IllegalBlockSizeException e) {
			log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	/* convert string to hex */
	public static String stringToHex(byte bytes[]) {

		StringBuilder sb = new StringBuilder(bytes.length * 2);
		Formatter formatter = new Formatter(sb);
		for (byte b : bytes) {
			formatter.format("%08X", b);
		}
		formatter.close();
		return sb.toString();
	}

	public static String bitCutStr(String str) {
		int j = 0;
		String encryptedKey = str;
		String encTemp = "";

		String temp = encryptedKey;
		while (true) {
			j = temp.length();
			if (j > 64) {
				encTemp = encTemp + temp.substring(0, 64) + "\n";
			} else {
				encTemp = encTemp + temp.substring(0, j) + "\n";
			}

			j = temp.length();

			if (j > 64) {
				temp = temp.substring(64);
			}
			if (j <= 64)
				break;
		}
		return encTemp;
	}

	public String EncryptString(String p_inStr, long p_inStrLen, String p_outStr, long p_outStrLen,
			SecretKeySpec p_secreteKey)
			throws NoSuchProviderException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
		// log.info("Inside EncryptString() of CryptJava");
		byte[] ivBytes = new byte[16];
		ivBytes[0] = 0;
		ivBytes[1] = 0;
		ivBytes[2] = 0;
		ivBytes[3] = 0;
		ivBytes[4] = 0;
		ivBytes[5] = 0;
		ivBytes[6] = 0;
		ivBytes[7] = 0;
		ivBytes[8] = 0;
		ivBytes[9] = 0;
		ivBytes[10] = 0;
		ivBytes[11] = 0;
		ivBytes[12] = 0;
		ivBytes[13] = 0;
		ivBytes[14] = 0;
		ivBytes[15] = 0;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

		Cipher dcipher = null;

		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			dcipher.init(Cipher.ENCRYPT_MODE, p_secreteKey, ivSpec);
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(p_inStr.getBytes("UTF-8"));
			p_outStr = new String(utf8, "ISO-8859-1");
		} catch (IllegalBlockSizeException e) {
			log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}

		StringBuilder l_hexKeyPtr = new StringBuilder();
		int l_result = p_outStr.length();

		char[] array = new char[l_result];
		array = p_outStr.toCharArray();
		for (int cnt = 0; cnt < l_result; cnt++) {
			String hex = Integer.toHexString((int) array[cnt] & 0xFFFF);
			StringBuffer ostr = new StringBuffer();
			for (int j = 0; j < 8 - hex.length(); j++)
				ostr.append("0");
			ostr.append(hex.toUpperCase());
			l_hexKeyPtr.append(ostr);
		}

		log.info("End of  EncryptString() of CryptJava");
		return l_hexKeyPtr.toString();
	}

	public String DecryptString(String p_inStr, long p_inStrLen, String p_outStr, long p_outStrLen,
			SecretKeySpec p_secreteKey)
			throws NoSuchProviderException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
		p_outStr = null;
		p_outStrLen = 0;

		char[] l_encKey = new char[50000 + 1];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;
		if (p_inStr == null || p_inStr.length() < 8) {
			return " ";
		}

		for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 8) {
			l_buf = p_inStr.substring(cnt, cnt + 8);
			l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
			l_encKey[l_encKeyLen] = (char) l_encChar;
			l_encKeyLen++;
		}

		byte[] b = new byte[l_encKeyLen];

		for (int i = 0; i < b.length; i++) {
			b[i] = (byte) l_encKey[i];
		}

		byte[] ivBytes = new byte[16];
		ivBytes[0] = 0;
		ivBytes[1] = 0;
		ivBytes[2] = 0;
		ivBytes[3] = 0;
		ivBytes[4] = 0;
		ivBytes[5] = 0;
		ivBytes[6] = 0;
		ivBytes[7] = 0;
		ivBytes[8] = 0;
		ivBytes[9] = 0;
		ivBytes[10] = 0;
		ivBytes[11] = 0;
		ivBytes[12] = 0;
		ivBytes[13] = 0;
		ivBytes[14] = 0;
		ivBytes[15] = 0;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		// IvParameterSpec ivSpec = new
		// IvParameterSpec("AAAAAAAAAAAAAAAA".getBytes("UTF-8"));
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		Cipher dcipher = null;

		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			dcipher.init(Cipher.DECRYPT_MODE, p_secreteKey, ivSpec);
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}

		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(b);
			p_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {
			log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
		log.info("End of  DecryptString() of CryptJava");
		return p_outStr;
	}

	public static byte[] hexStringToByteArray(String s) {
		int len = s.length();
		byte[] data = new byte[len / 8];
		for (int i = 0; i < len; i += 8) {
			data[i / 8] = (byte) ((Character.digit(s.charAt(i + 6), 16) << 4) + Character.digit(s.charAt(i + 7), 16));
		}
		return data;
	}

	public String Init(long p_threadID, String p_encryptMethod, String p_privateKeyFileName) {
		m_threadID = p_threadID;
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		try {
			m_rsaCipher = Cipher.getInstance("RSA/None/PKCS1Padding", "BC");
			m_rsaECBCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "BC");
			m_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]", e);
			return "ERROR";
		} catch (NoSuchProviderException e) {
			log.error("TID[" + m_threadID + "]", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("TID[" + m_threadID + "]", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
		return " ";
	}

	public String DecryptFile(String p_inFileName, String p_outFileName, String p_passPhrase, int p_passPhraseLen,
			boolean p_passPhraseEncrypted, boolean p_encrypt, long p_requestID, String p_encXferTypeAlgo) {
		try {
			String l_passPhrase = null;
			long l_passPhraseLen = 0;
			if (p_passPhraseEncrypted == true) {
				l_passPhrase = DecryptPassPhrase(p_passPhrase, p_passPhraseLen, l_passPhrase, l_passPhraseLen,
						p_requestID);
				l_passPhraseLen = l_passPhrase.length();
			} else {
				l_passPhraseLen = p_passPhraseLen;
				l_passPhrase = p_passPhrase;
			}

			// ************************************CIPHER
			// IMPLEMENTATION*****************************************
			byte[] ivBytes = null;
			if (p_encXferTypeAlgo.equalsIgnoreCase("AES")) {
				ivBytes = new byte[16];
				ivBytes[0] = 0;
				ivBytes[1] = 0;
				ivBytes[2] = 0;
				ivBytes[3] = 0;
				ivBytes[4] = 0;
				ivBytes[5] = 0;
				ivBytes[6] = 0;
				ivBytes[7] = 0;
				ivBytes[8] = 0;
				ivBytes[9] = 0;
				ivBytes[10] = 0;
				ivBytes[11] = 0;
				ivBytes[12] = 0;
				ivBytes[13] = 0;
				ivBytes[14] = 0;
				ivBytes[15] = 0;
			} else {
				ivBytes = new byte[8];
				ivBytes[0] = 0;
				ivBytes[1] = 0;
				ivBytes[2] = 0;
				ivBytes[3] = 0;
				ivBytes[4] = 0;
				ivBytes[5] = 0;
				ivBytes[6] = 0;
				ivBytes[7] = 0;
			}
			// Key Generation
			byte[] keyBytes = null;
			keyBytes = l_passPhrase.getBytes();
			SecretKey key = null;
			if (p_encXferTypeAlgo.equalsIgnoreCase("AES")) {
				key = new SecretKeySpec(keyBytes, "AES");
			} else {
				DESKeySpec spec = null;
				try {
					spec = new DESKeySpec(keyBytes);
				} catch (InvalidKeyException e2) {
					log.error("TID[" + m_threadID + "]", e2);
					return "ERROR";
				}

				SecretKeyFactory keyFactory = null;
				try {
					keyFactory = SecretKeyFactory.getInstance("DES");
				} catch (NoSuchAlgorithmException e2) {
					log.error("TID[" + m_threadID + "]", e2);
					return "ERROR";
				}
				try {
					key = keyFactory.generateSecret(spec);
				} catch (InvalidKeySpecException e2) {
					log.error("TID[" + m_threadID + "]", e2);
					return "ERROR";
				}
			}

			Cipher dcipher = null;
			AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivBytes);
			try {
				dcipher = Cipher.getInstance(p_encXferTypeAlgo + "/CBC/PKCS5Padding");
				dcipher.init(Cipher.DECRYPT_MODE, key, paramSpec);
				InputStream in = new FileInputStream(p_inFileName);
				OutputStream out = new FileOutputStream(p_outFileName);

				in = new CipherInputStream(in, dcipher);
				byte[] buf = new byte[102400];
				int numRead = 0;
				while ((numRead = in.read(buf)) >= 0) {
					out.write(buf, 0, numRead);
				}
				in.close();
				out.close();
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (FileNotFoundException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (IOException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
		return "SUCCESS";
	}

	public String EncryptFile(String p_inFileName, String p_outFileName, String p_passPhrase, int p_passPhraseLen,
			boolean p_passPhraseEncrypted, boolean p_encrypt, long p_requestID, String p_encXferTypeAlgo) {
		try {
			String l_passPhrase = null;
			long l_passPhraseLen = 0;
			if (p_passPhraseEncrypted == true) {
				l_passPhrase = DecryptPassPhrase(p_passPhrase, p_passPhraseLen, l_passPhrase, l_passPhraseLen,
						p_requestID);
				l_passPhraseLen = l_passPhrase.length();
			} else {
				l_passPhraseLen = p_passPhraseLen;
				l_passPhrase = p_passPhrase;
			}
			if (l_passPhrase.equals("ERROR")) {
				return "ERROR";
			}
			// ************************************CIPHER
			// IMPLEMENTATION*****************************************
			byte[] ivBytes = null;
			// Security.addProvider(new
			// org.bouncycastle.jce.provider.BouncyCastleProvider());
			// Key Generation
			byte[] keyBytes = null;
			Cipher ecipher = null;
			SecretKey key = null;
			// log.info("EncryptFile passPhrase: "+l_passPhrase);
			keyBytes = l_passPhrase.getBytes();
			try {
				ecipher = Cipher.getInstance(p_encXferTypeAlgo + "/CBC/PKCS5Padding");
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "] NoSuchAlgorithmException :: ", e);
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "] NoSuchPaddingException :: ", e);
			}
			if (p_encXferTypeAlgo.equalsIgnoreCase("AES")) {
				ivBytes = new byte[16];
				ivBytes[0] = 0;
				ivBytes[1] = 0;
				ivBytes[2] = 0;
				ivBytes[3] = 0;
				ivBytes[4] = 0;
				ivBytes[5] = 0;
				ivBytes[6] = 0;
				ivBytes[7] = 0;
				ivBytes[8] = 0;
				ivBytes[9] = 0;
				ivBytes[10] = 0;
				ivBytes[11] = 0;
				ivBytes[12] = 0;
				ivBytes[13] = 0;
				ivBytes[14] = 0;
				ivBytes[15] = 0;
				key = new SecretKeySpec(keyBytes, "AES");
				IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
				try {
					ecipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
				} catch (InvalidKeyException e) {
					log.error("TID[" + m_threadID + "] InvalidKeyException :: ", e);
				} catch (InvalidAlgorithmParameterException e) {
					log.error("TID[" + m_threadID + "] InvalidAlgorithmParameterException :: ", e);
				}
			} else {
				ivBytes = new byte[8];
				ivBytes[0] = 0;
				ivBytes[1] = 0;
				ivBytes[2] = 0;
				ivBytes[3] = 0;
				ivBytes[4] = 0;
				ivBytes[5] = 0;
				ivBytes[6] = 0;
				ivBytes[7] = 0;
				DESKeySpec spec = null;
				try {
					spec = new DESKeySpec(keyBytes);
				} catch (InvalidKeyException e) {
					log.error("TID[" + m_threadID + "]", e);
					return "ERROR";
				}

				SecretKeyFactory keyFactory = null;
				try {
					keyFactory = SecretKeyFactory.getInstance("DES");
				} catch (NoSuchAlgorithmException e) {
					log.error("TID[" + m_threadID + "]", e);
					return "ERROR";
				}
				try {
					key = keyFactory.generateSecret(spec);
				} catch (InvalidKeySpecException e) {
					log.error("TID[" + m_threadID + "]", e);
					return "ERROR";
				}
				AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivBytes);
				try {
					ecipher.init(Cipher.ENCRYPT_MODE, key, paramSpec);
				} catch (InvalidKeyException e) {
					log.error("TID[" + m_threadID + "] InvalidKeyException :: ", e);
				} catch (InvalidAlgorithmParameterException e) {
					log.error("TID[" + m_threadID + "] InvalidAlgorithmParameterException :: ", e);
				}
			}
			try {
				byte[] buf = new byte[102400];

				InputStream in = new FileInputStream(p_inFileName);
				OutputStream out = new FileOutputStream(p_outFileName);

				out = new CipherOutputStream(out, ecipher);

				int numRead = 0;
				while ((numRead = in.read(buf)) >= 0) {
					out.write(buf, 0, numRead);
				}
				in.close();
				out.close();
			} catch (FileNotFoundException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (IOException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
		return "SUCCESS";
	}

	String DecryptPassPhrase(String p_encPassPhrase, long p_encPassPhraseLen, String p_passPhrase, long p_passPhraseLen,
			long p_requestID) {
		try {
			String l_key = "";
			byte[] l_encKey = new byte[1024];
			int l_encKeyLen = 0;
			String l_buf;
			int l_encChar = 0;
			
			
			// Step 1 : Convert HEX to encrypted password
			for (int cnt = 0; cnt < p_encPassPhraseLen; cnt = cnt + 8) {
				l_buf = p_encPassPhrase.substring(cnt, cnt + 8);
				l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
				l_encKey[l_encKeyLen] = (byte) l_encChar;
				l_encKeyLen++;
			}

			byte[] plainText = null;
			try {
				m_rsaECBCipher.init(Cipher.DECRYPT_MODE, m_privateKey);
				plainText = m_rsaECBCipher.doFinal(l_encKey, 0, l_encKeyLen);
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]", e);
				return "ERROR";
			}
			if (plainText != null)
				l_key = new String(plainText);

			return l_key;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public PublicKey getPublicKeyFromPem(String pem) {
		PublicKey pubKey = null;
		try {
			InputStream stream = new ByteArrayInputStream(pem.getBytes("UTF-8"));
			PEMReader reader = new PEMReader(stream);
			byte[] bytes = reader.getDerBytes();
			if (PEMReader.PUBLIC_X509_MARKER.equals(reader.getBeginMarker())) {
				KeySpec keySpec = new X509EncodedKeySpec(bytes);
				KeyFactory fac = KeyFactory.getInstance("RSA");
				pubKey = fac.generatePublic(keySpec);
			} else if (PEMReader.CERTIFICATE_X509_MARKER.equals(reader.getBeginMarker())) {
				pubKey = getPublicKeyFromDerCert(bytes);
			} else {
				throw new IOException(
						"Invalid PEM fileL: Unknown marker for " + " public key or cert " + reader.getBeginMarker());
			}
		} catch (UnsupportedEncodingException e) {
			log.error("TID[" + m_threadID + "]", e);
		} catch (IOException e) {
			log.error("TID[" + m_threadID + "]", e);
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]", e);
		} catch (InvalidKeySpecException e) {
			log.error("TID[" + m_threadID + "]", e);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}

		return pubKey;
	}

	public String getSocketDataByString(String p_recvData, long len, BufferedReader socketInput) {
		try {
			long dataLen1 = 0;
			long totalBytesRead = 0;
			int bytesRead = 0;
			char[] recvData = new char[50000 + 1];
			recvData[0] = '\0';
			boolean errorInReading = false;
			boolean firstRead = false;
			String messageFromServer = "";

			dataLen1 = len;
			int remBytes = 0;

			while (totalBytesRead < dataLen1) {
				recvData[0] = '\0';
				bytesRead = 0;
				remBytes = (int) (dataLen1 - totalBytesRead);
				if ((remBytes) > 50000)// Condition to read greater than 50000byte data By Vagesh Sir on Dated 4Jan2013
										// to read last byte in agentlogview from socket
				{
					try {
						bytesRead = socketInput.read(recvData, 0, 50000);
					} catch (IOException ioe) {
						log.error("IOException  :", ioe);
					}
				} else {
					try {
						bytesRead = socketInput.read(recvData, 0, remBytes);
						log.info("No Of Bytes Read From Socket :: " + bytesRead);
					} catch (IOException ioe) {
						log.error("IOException  :", ioe);
					}
				}
				if (bytesRead == -1) {
					errorInReading = true;
					break;
				} else if (bytesRead > 0) {
					recvData[bytesRead] = '\0';
					totalBytesRead += bytesRead;
					String a = String.valueOf(recvData, 0, bytesRead);
					messageFromServer += a;
					firstRead = true;
				}
				if ((errorInReading == true) && (firstRead == false)) {
					messageFromServer = "ERROR";
				}
			}
			log.info("End of getSocketDataByString");
			return messageFromServer;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String EncryptString_New(String p_inStr, long p_inStrLen) {
		try {
			Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
			byte[] ivBytes = new byte[16]; // Initialization not required

			Cipher l_aesCipher = null;
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			String l_secKey = "QAZXSWEDC17895er";
			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = l_secKey.getBytes("UTF-8");
				l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			try {
				try {
					l_aesCipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
				} catch (InvalidAlgorithmParameterException e) {
					log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				}
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}
			byte[] utf8;
			String l_outStr = "";
			try {
				utf8 = l_aesCipher.doFinal(p_inStr.getBytes());
				l_outStr = new String(utf8, "ISO-8859-1");
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}

			StringBuilder l_hexKeyPtr = new StringBuilder();
			int l_result = l_outStr.length();
			String l_padding = "00";
			String hex = "";
			String l_paddedHex = "";
			for (int cnt = 0; cnt < l_result; cnt++) {

				hex = Integer.toHexString((int) l_outStr.charAt(cnt) & 0xFFFF); // Pravin - 13-Mar-2017
				l_paddedHex = l_padding.substring(hex.length()) + hex.toUpperCase(); // Pravin - 13-Mar-2017
				l_hexKeyPtr.append(l_paddedHex);
			}
			return l_hexKeyPtr.toString();
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String decryptStringWithToken(String p_inStr, long p_inStrLen) {
		try {
			byte[] l_encKey = new byte[20000 + 1];
			int l_encKeyLen = 0;
			String l_buf = null;
			int l_encChar = 0;

			if (p_inStr == null || p_inStr.length() < 2) {
				return "ERROR";
			}
			try {
				for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
					l_buf = p_inStr.substring(cnt, cnt + 2);
					l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
					l_encKey[l_encKeyLen] = (byte) l_encChar;
					l_encKeyLen++;
				}
			} catch (Exception e) {
				return "ERROR";
			}

			byte[] ivBytes = new byte[16]; // automatically array is initialized to 0 so no need for specific
											// initialization
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			String l_secreteKey = "QAZXSWEDC17895er";

			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = l_secreteKey.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			Cipher l_aesCipher = null;
			try {
				l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
				return "ERROR";
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
				return "ERROR";
			}
			try {
				l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				return "ERROR";
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}
			String l_outStr = "";
			byte[] utf8;
			try {
				utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
				l_outStr = new String(utf8);
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			}
			return l_outStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String sha1EncryptPass(String input) {
		log.info("Inside sha1EncryptPass of crypt JAVA");
		StringBuffer sb = new StringBuffer();
		MessageDigest mDigest;
		try {
			mDigest = MessageDigest.getInstance("SHA1");
			byte[] result = mDigest.digest(input.getBytes());

			for (int i = 0; i < result.length; i++) {
				sb.append(Integer.toString((result[i] & 0xff) + 0x100, 16).substring(1));
			}
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		log.info("End of sha1EncryptPass of crypt JAVA");
		return sb.toString();
	}

	public String EncryptWithToken(String p_inStr, long p_inStrLen) {
		try {
			Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
			byte[] ivBytes = new byte[16]; // Initialization not required

			Cipher l_aesCipher = null;
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			String l_secKey = "QAZXSWEDC17895er";
			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = l_secKey.getBytes("UTF-8");
				l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			try {
				try {

					l_aesCipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
				} catch (InvalidAlgorithmParameterException e) {
					log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				}
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}
			byte[] utf8;
			String l_outStr = "";
			try {
				utf8 = l_aesCipher.doFinal(p_inStr.getBytes());
				l_outStr = new String(utf8, "ISO-8859-1");
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}

			StringBuilder l_hexKeyPtr = new StringBuilder();
			int l_result = l_outStr.length();
			String l_padding = "00";
			String hex = "";
			String l_paddedHex = "";
			for (int cnt = 0; cnt < l_result; cnt++) {
				hex = Integer.toHexString((int) l_outStr.charAt(cnt) & 0xFFFF); // Pravin - 13-Mar-2017
				l_paddedHex = l_padding.substring(hex.length()) + hex.toUpperCase(); // Pravin - 13-Mar-2017
				l_hexKeyPtr.append(l_paddedHex);
			}
			return l_hexKeyPtr.toString();
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String DecryptWithToken(String p_inStr, long p_inStrLen) {
		try {
			byte[] l_encKey = new byte[p_inStr.length()];
			int l_encKeyLen = 0;
			String l_buf = null;
			int l_encChar = 0;

			if (p_inStr == null || p_inStr.length() < 2) {
				return " ";
			}

			for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
				l_buf = p_inStr.substring(cnt, cnt + 2);
				l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion

				l_encKey[l_encKeyLen] = (byte) l_encChar;
				l_encKeyLen++;
			}
			byte[] ivBytes = new byte[16]; // automatically array is initialized to 0 so no need for specific
											// initialization
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			String l_secreteKey = "QAZXSWEDC17895er";

			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = l_secreteKey.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			Cipher l_aesCipher = null;
			try {
				l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
			}
			try {
				l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				return "ERROR";
			}
			String l_outStr = "";
			byte[] utf8;
			try {
				utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
				l_outStr = new String(utf8);
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			}
			return l_outStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public PrivateKey getPrivateKeyFromPem(String pem) {
		KeySpec keySpec = null;
		try {
			InputStream stream = new ByteArrayInputStream(pem.getBytes("UTF-8"));
			PEMReader reader = new PEMReader(stream);
			byte[] bytes = reader.getDerBytes();

			if (PEMReader.PRIVATE_PKCS1_MARKER.equals(reader.getBeginMarker())) {
				keySpec = (new PKCS1EncodedKeySpec(bytes)).getKeySpec();
			} else if (PEMReader.PRIVATE_PKCS8_MARKER.equals(reader.getBeginMarker())) {
				keySpec = new PKCS8EncodedKeySpec(bytes);
			} else {
				throw new IOException(
						"Invalid PEM file: Unknown marker " + "for private key " + reader.getBeginMarker());
			}

			KeyFactory fac = KeyFactory.getInstance("RSA");
			return fac.generatePrivate(keySpec);
		} catch (UnsupportedEncodingException e) {
			log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
		} catch (IOException e) {
			log.error("TID[" + m_threadID + "]: IOException ", e);
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
		} catch (InvalidKeySpecException e) {
			log.error("TID[" + m_threadID + "]: InvalidKeySpecException ", e);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		return (PrivateKey) keySpec;
	}

	private PublicKey getPublicKeyFromDerCert(byte[] certObject) {
		try {
			CertificateFactory fac = CertificateFactory.getInstance("X509");
			ByteArrayInputStream in = new ByteArrayInputStream(certObject);
			X509Certificate cert = (X509Certificate) fac.generateCertificate(in);
			return cert.getPublicKey();
		} catch (GeneralSecurityException e) {
			log.error("TID[" + m_threadID + "]: GeneralSecurityException ", e);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		return null;
	}

	public String ExecuteCryptCommand(String p_cmd, String p_response, long p_maxResponseLen) {
		try {
			String ptr;
			p_response = " ";
			Process p = null;
			try {
				p = Runtime.getRuntime().exec(p_cmd);
			} catch (IOException e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
				return "ERROR";
			}
			BufferedReader stdInput = new BufferedReader(new InputStreamReader(p.getInputStream()));
			BufferedReader stdError = new BufferedReader(new InputStreamReader(p.getErrorStream()));
			try {
				while ((ptr = stdInput.readLine()) != null) {

					p_response += ptr;
				}
				String s;
				while ((s = stdError.readLine()) != null) {
					log.info(s);
				}
			} catch (IOException e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
				return "ERROR";
			}
			return p_response;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	// ******************************************************************************************************************************************************

	String GenerateKey() {
		try {
			m_key = new char[16];
			m_iv = new char[8];
			// status = "SUCCESS";
			for (int i = 0; i < 16; i++) {
				m_key[i] = (char) (50 + i);
			}
			for (int i = 0; i < 8; i++) {
				m_iv[i] = (char) (60 + i);
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
		return "SUCCESS";
	}

	String ResetKey() {
		m_key = null;
		m_iv = null;
		return "SUCCESS";
	}

	public String GenrateRandomString(String p_randomString) {
		try {
			char[] l_randomString = new char[50 + 1];
			String l_tempString = "ABCDEFGHIJKLMONPQRSTUVWXYZ1234567890!@#$%^&*()[]-+abcdefghijklmnopqrstuvwxyz,.<>;':{}~|_";

			long l_tempStrLen = 0;

			l_tempStrLen = l_tempString.length();

			Random rand = new Random(System.currentTimeMillis());
			for (int iCnt = 0; iCnt < 50; iCnt++) {
				l_randomString[iCnt] = l_tempString.charAt((int) (rand.nextInt() % l_tempStrLen));
			}

			p_randomString = l_randomString.toString();

			return p_randomString;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String EncryptString(String p_inStr, long p_inStrLen, String p_outStr, long p_outStrLen,
			String p_secreteKey) {
		try {
			byte[] ivBytes = new byte[16]; // Initialization not required

			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			if (p_secreteKey == null) {
				p_secreteKey = m_key.toString();
			}
			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = p_secreteKey.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			try {
				try {
					m_aesCipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
				} catch (InvalidAlgorithmParameterException e) {
					log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				}
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}
			byte[] utf8;
			try {
				utf8 = m_aesCipher.doFinal(p_inStr.getBytes());
				p_outStr = new String(utf8, "ISO-8859-1");
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}

			StringBuilder l_hexKeyPtr = new StringBuilder();
			int l_result = p_outStr.length();
			String l_padding = "00000000";
			String hex = "";
			String l_paddedHex = "";
			for (int cnt = 0; cnt < l_result; cnt++) {
				hex = Integer.toHexString((int) p_outStr.charAt(cnt) & 0xFFFF); // Pravin - 13-Mar-2017
				l_paddedHex = l_padding.substring(hex.length()) + hex.toUpperCase(); // Pravin - 13-Mar-2017
				l_hexKeyPtr.append(l_paddedHex);
			}
			return l_hexKeyPtr.toString();
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String DecryptString(String p_inStr, long p_inStrLen, String p_outStr, long p_outStrLen,
			String p_secreteKey) {
		try {
			p_outStr = null;
			p_outStrLen = 0;
			byte[] l_encKey = new byte[p_inStr.length() + 1]; // added by bhagyashri for 3000 file
			int l_encKeyLen = 0;
			String l_buf = null;
			int l_encChar = 0;

			if (p_inStr == null || p_inStr.length() < 8) {
				return " ";
			}

			for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 8) {
				l_buf = p_inStr.substring(cnt, cnt + 8);
				l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
				l_encKey[l_encKeyLen] = (byte) l_encChar;
				l_encKeyLen++;
			}

			byte[] ivBytes = new byte[16]; // automatically array is initialized to 0 so no need for specific
											// initialization

			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			if (p_secreteKey == null) {
				p_secreteKey = m_key.toString();
			}

			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = p_secreteKey.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			try {
				m_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (NoSuchAlgorithmException e1) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e1);
			} catch (NoSuchPaddingException e1) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e1);
			}
			try {
				m_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}

			byte[] utf8;
			try {
				utf8 = m_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
				p_outStr = new String(utf8);
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			}
			return p_outStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	String EncryptDataUsingPublicKey(String p_inputData, String p_encOutData, java.security.Key p_publicKey) {
		try {
			int l_result = 0;
			StringBuffer l_hexKeyPtr = new StringBuffer();
			byte[] cipherText = null;
			java.security.SecureRandom random = new java.security.SecureRandom();
			try {
				m_rsaCipher.init(Cipher.ENCRYPT_MODE, p_publicKey, random);
				cipherText = m_rsaCipher.doFinal(p_inputData.getBytes("ISO-8859-1"));
				p_encOutData = new String(cipherText, "ISO-8859-1");
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}

			l_result = p_encOutData.length();

			String l_padding = "00000000";
			String hex = "";
			String l_paddedHex = "";
			for (int cnt = 0; cnt < l_result; cnt++) {
				hex = Integer.toHexString((int) p_encOutData.charAt(cnt) & 0xFFFF); // Pravin - 13-Mar-2017
				l_paddedHex = l_padding.substring(hex.length()) + hex.toUpperCase(); // Pravin - 13-Mar-2017
				l_hexKeyPtr.append(l_paddedHex);
			}
			return l_hexKeyPtr.toString();
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	String DecryptDataUsingPrivateKey(String p_encInData, long p_encInDataLen, String p_drcData,
			PrivateKey p_privateKey) {
		try {
			byte[] l_encKey = new byte[p_encInData.length()];
			String l_buf = null;
			int l_encChar = 0;
			int l_encKeyLen = 0;

			for (int cnt = 0; cnt < p_encInDataLen; cnt = cnt + 8) {
				l_buf = p_encInData.substring(cnt, cnt + 8);
				l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
				l_encKey[l_encKeyLen] = (byte) l_encChar;
				l_encKeyLen++;
			}

			byte[] plainText = null;

			try {
				m_rsaCipher.init(Cipher.DECRYPT_MODE, p_privateKey);
				plainText = m_rsaCipher.doFinal(l_encKey, 0, l_encKeyLen);
			} catch (InvalidKeyException e1) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e1);
				return "ERROR";
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			}
			return new String(plainText);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public byte[] getBytesFromFile(File file) {
		try {
			InputStream is = new FileInputStream(file);

			// Get the size of the file
			long length = file.length();

			if (length > Integer.MAX_VALUE) {
				// File is too large
			}

			// Create the byte array to hold the data
			byte[] bytes = new byte[(int) length];

			// Read in the bytes
			int offset = 0;
			int numRead = 0;
			while (offset < bytes.length && (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
				offset += numRead;
			}
			if (is != null)
				is.close();

			// Ensure all the bytes have been read in
			if (offset < bytes.length) {
				throw new IOException("Could not completely read file " + file.getName());
			}

			// Close the input stream and return bytes
			is.close();
			return bytes;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		return null;

		// New Code Ended on Date-28 March 2016
	}

	// Method copied from agent Module
	public String decryptLicensedKey(String p_inStr, long p_inStrLen) {
		try {
			byte[] l_encKey = new byte[20000 + 1];
			int l_encKeyLen = 0;
			String l_buf = null;
			int l_encChar = 0;

			if (p_inStr == null || p_inStr.length() < 2) {
				return "ERROR";
			}
			try {
				for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
					l_buf = p_inStr.substring(cnt, cnt + 2);
					l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
					l_encKey[l_encKeyLen] = (byte) l_encChar;
					l_encKeyLen++;
				}
			} catch (Exception e) {
				return "ERROR";
			}

			byte[] ivBytes = new byte[16]; // automatically array is initialized to 0 so no need for specific
											// initialization
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			String l_secreteKey = "QAZXSWEDC17895er";

			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = l_secreteKey.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			Cipher l_aesCipher = null;
			try {
				l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
				return "ERROR";
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
				return "ERROR";
			}
			try {
				l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				return "ERROR";
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}
			String l_outStr = "";
			byte[] utf8;
			try {
				utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
				l_outStr = new String(utf8);
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			}
			return l_outStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String EncryptString(String p_inStr, String p_randomKey) {
		try {
			log.info("Inside encrypString for token in CryptJava");
			final SecretKeySpec secretKey = new SecretKeySpec(p_randomKey.getBytes(), "AES");

			byte[] ivBytes = new byte[16];
			ivBytes[0] = 0;
			ivBytes[1] = 0;
			ivBytes[2] = 0;
			ivBytes[3] = 0;
			ivBytes[4] = 0;
			ivBytes[5] = 0;
			ivBytes[6] = 0;
			ivBytes[7] = 0;
			ivBytes[8] = 0;
			ivBytes[9] = 0;
			ivBytes[10] = 0;
			ivBytes[11] = 0;
			ivBytes[12] = 0;
			ivBytes[13] = 0;
			ivBytes[14] = 0;
			ivBytes[15] = 0;
			// IvParameterSpec ivSpec = new
			// IvParameterSpec("AAAAAAAAAAAAAAAA".getBytes("UTF-8"));
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
			Cipher dcipher = null;

			try {
				dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
				// AES/ECB/NoPadding
				dcipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
				return "ERROR";
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
				return "ERROR";
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				return "ERROR";
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
			}
			byte[] utf8;
			try {
				utf8 = dcipher.doFinal(p_inStr.getBytes("UTF-8"));
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
				return "ERROR";
			}

			String encodedStr = Base64.encodeBytes(utf8);
			log.info("End of  encrypString for token in CryptJava");
			return encodedStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}

	}

	public String DecryptString(String p_inStr, String p_randomKey) {
		try {
			log.info("Inside DecryptString for token in CryptJava");
			final SecretKeySpec secretKey = new SecretKeySpec(p_randomKey.getBytes(), "AES");
			String p_outStr = "";
			p_outStr = null;

			if (p_inStr == null || p_inStr.length() < 8) {
				return " ";
			}
			byte[] b = Base64.decode(p_inStr);

			byte[] ivBytes = new byte[16];
			ivBytes[0] = 0;
			ivBytes[1] = 0;
			ivBytes[2] = 0;
			ivBytes[3] = 0;
			ivBytes[4] = 0;
			ivBytes[5] = 0;
			ivBytes[6] = 0;
			ivBytes[7] = 0;
			ivBytes[8] = 0;
			ivBytes[9] = 0;
			ivBytes[10] = 0;
			ivBytes[11] = 0;
			ivBytes[12] = 0;
			ivBytes[13] = 0;
			ivBytes[14] = 0;
			ivBytes[15] = 0;
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			// IvParameterSpec ivSpec = new
			// IvParameterSpec("AAAAAAAAAAAAAAAA".getBytes("UTF-8"));
			Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
			Cipher dcipher = null;
			try {
				dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
				dcipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
				return "ERROR";
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
				return "ERROR";
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				return "ERROR";
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
				return "ERROR";
			}

			byte[] utf8;
			try {
				utf8 = dcipher.doFinal(b);
				p_outStr = new String(utf8);
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
				return "ERROR";
			}
			log.info("End of  DecryptString for token in CryptJava");
			return p_outStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String decryptText(String p_key, String p_data) {
		try {
			p_key = bitCutStr(p_key);
			KeyFactory kf = KeyFactory.getInstance("RSA");
			byte[] encodedPv = Base64.decode(p_key);
			PKCS8EncodedKeySpec keySpecPv = new PKCS8EncodedKeySpec(encodedPv);

			PrivateKey privateKey = kf.generatePrivate(keySpecPv);
			Cipher cipher = Cipher.getInstance("RSA");
			cipher.init(Cipher.DECRYPT_MODE, privateKey);
			byte[] decString = cipher.doFinal(Base64.decode(p_data));
			byte[] finalString = Base64.decode(new String(decString));
			return new String(finalString);
		} catch (NoSuchAlgorithmException e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (InvalidKeySpecException e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (IllegalBlockSizeException e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}

	public String decryptString_New(String p_inStr, long p_inStrLen) {
		try {
			byte[] l_encKey = new byte[p_inStr.length()];
			int l_encKeyLen = 0;
			String l_buf = null;
			int l_encChar = 0;

			if (p_inStr == null || p_inStr.length() < 2) {
				return "ERROR";
			}
			try {
				for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
					l_buf = p_inStr.substring(cnt, cnt + 2);
					l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
					l_encKey[l_encKeyLen] = (byte) l_encChar;
					l_encKeyLen++;
				}
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "]: Exception ", e);
				return "ERROR";
			}

			byte[] ivBytes = new byte[16]; // automatically array is initialized to 0 so no need for specific
											// initialization
			IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
			String l_secreteKey = "QAZXSWEDC17895er";

			// Key Generation
			byte[] keyBytes = null;
			try {
				keyBytes = l_secreteKey.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				log.error("TID[" + m_threadID + "]: UnsupportedEncodingException ", e);
				return "ERROR";
			}
			SecretKey key = new SecretKeySpec(keyBytes, "AES");
			;
			Cipher l_aesCipher = null;
			try {
				l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			} catch (NoSuchAlgorithmException e) {
				log.error("TID[" + m_threadID + "]: NoSuchAlgorithmException ", e);
				return "ERROR";
			} catch (NoSuchPaddingException e) {
				log.error("TID[" + m_threadID + "]: NoSuchPaddingException ", e);
				return "ERROR";
			}
			try {
				l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("TID[" + m_threadID + "]: InvalidAlgorithmParameterException ", e);
				return "ERROR";
			} catch (InvalidKeyException e) {
				log.error("TID[" + m_threadID + "]: InvalidKeyException ", e);
				return "ERROR";
			}
			String l_outStr = "";
			byte[] utf8;
			try {
				utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
				l_outStr = new String(utf8);
			} catch (IllegalBlockSizeException e) {
				log.error("TID[" + m_threadID + "]: IllegalBlockSizeException ", e);
				return "ERROR";
			} catch (BadPaddingException e) {
				log.error("TID[" + m_threadID + "]: BadPaddingException ", e);
				return "ERROR";
			}
			return l_outStr;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
			return "ERROR";
		}
	}
}
