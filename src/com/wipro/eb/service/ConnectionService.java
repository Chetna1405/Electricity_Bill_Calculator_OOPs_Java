package com.wipro.eb.service;

import java.util.Set ; 
import com.wipro.eb.entity.Commercial;
import com.wipro.eb.entity.Connection ;
import com.wipro.eb.entity.Domestic;
import com.wipro.eb.exception.InvalidConnectionException;
import com.wipro.eb.exception.InvalidReadingException;

public class ConnectionService {
	String commercial = "Commercial" ;
	String domestic = "Domestic" ;
	
	public boolean validate(int currentReading , int previousReading , String type) throws InvalidReadingException , InvalidConnectionException{
		if(currentReading < previousReading || currentReading < 0 || previousReading < 0) {
			throw new InvalidReadingException() ;
		}
		Set<String> validTypes = Set.of(commercial , domestic);
		if (!validTypes.contains(type)) {			
		    throw new InvalidConnectionException();
		}
		return true ;
	}
	
	public float calculateBillAmt(int currentReading , int previousReading , String type) {
		try {
			if(validate(currentReading, previousReading, type)) {
				if(type.equals("Domestic")) {
					float[] slabs = { 2.3f , 4.2f , 5.5f} ;
					Connection connection = new Domestic(previousReading, currentReading, slabs) ;
					float bill = connection.computeBill();
					return bill ;
				}else {
					float[] slabs = {5.2f ,  6.8f , 8.3f} ;
					Connection connection = new Commercial(previousReading, currentReading, slabs);
					float bill = connection.computeBill();
					return bill ;
				}
			}
		}catch (InvalidReadingException e) {
			return -1 ;
		}catch (InvalidConnectionException e) {
			return -2;
		}
		return 0 ; 
	}

	public String generateBill(int currentReading , int previousReading , String type) {
		float bill = calculateBillAmt(currentReading, previousReading, type);
		if(bill == -1) {
			return "Incorrect Reading";
		}else if(bill == -2) {
			return "Invalid Connection Type" ;
		}else {
			return "Amount to be paid : " + bill ;
		}
	}
}
