package com.wipro.eb.entity;

public class Commercial extends Connection{
	float[] electricityDuty = {0.09f , 0.06f , 0.02f};
	public Commercial(int previousReading , int currentReading , float[] slabs) {
		super(previousReading, currentReading, slabs) ;
	}
	
	@Override
	public float computeBill() {
		// TODO Auto-generated method stub
		int units = super.currentReading - super.previousReading ;
		float[] slabs = super.slabs ; 
		float bill = 0f ; 
		
		//calculating bill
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
		
		//Adding electricity duty
		if(bill >= 10_000) {
			bill += bill * electricityDuty[0] ;
		}else if(bill >= 5000) {
			bill += bill * electricityDuty[1];
		}else if(bill < 5000){
			bill += bill * electricityDuty[2] ;
		}
		
		return bill;
	}
}
