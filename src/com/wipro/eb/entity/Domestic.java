package com.wipro.eb.entity;

public class Domestic extends Connection{
	
	public Domestic(int previousReading , int currentReading , float[] slabs) {
		super(previousReading, currentReading, slabs) ;
	}
	
	@Override
	public float computeBill() {
		
		int units = super.getCurrentReading() - super.getPreviousReading() ;
		float[] slabs = super.getSlabs() ; 
		float bill = 0f ; 
		
		if(units >= 100) {
			bill += (50)*slabs[0];
			bill += (50)*slabs[1] ;
			units = units - 100 ;
			bill += (units) * slabs[2] ;
		}else if(units > 50) {
			bill += (50)*slabs[0] ;
			units = units - 50 ;
			bill += (units) * slabs[1] ;
		}else if(units <= 50) {
			bill = units * slabs[0] ;
		}
		
		
		return bill;
	}
}
