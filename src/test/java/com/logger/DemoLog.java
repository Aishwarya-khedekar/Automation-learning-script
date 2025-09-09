package com.logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DemoLog {
	
public static void main(String[] args) {
	Logger log=LogManager.getFormatterLogger();
	
	log.fatal("This is a fatal message");
	log.error("This is a error message");
	log.warn ("This is a warn message");
	log.info ("This is an info message");
	log.debug ("This is a debug message");
	log.trace ("This is a trace message");
	
	
}

}
