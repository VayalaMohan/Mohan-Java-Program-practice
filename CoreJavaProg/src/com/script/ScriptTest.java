package com.script;

import java.io.FileReader;
import java.text.SimpleDateFormat;

import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
public class ScriptTest {
	
	public static void main(String[] args) {
		
		try {			

			
			ScriptEngine engine = new ScriptEngineManager().getEngineByName("nashorn");
			engine.eval(new FileReader("D:\\opt\\local\\script.js"));
			Invocable invocable = (Invocable) engine;

			SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-mm-dd");
	        String date = DATE_FORMAT.format(new java.util.Date());
	        //today = DATE_FORMAT.parse(date);
		
	        Object result = invocable.invokeFunction("getTranslationsList", date, date,
                    "LW_GATEWAY_DTDM_OWNR", "12345678", "oracle.jdbc.OracleDriver",
                    "jdbc:oracle:thin:@localhost:1521:XE", "D:\\DD", "ff", "");
              System.out.println(result);
			
		} catch (Exception e) {
			 System.out.println(e.toString());
		}
	}

}
