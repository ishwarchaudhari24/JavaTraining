package com.msedcl.main.service;

import org.springframework.stereotype.Service;

@Service
public class BillingService 
{
	private int numberOfPlates;
	private double ratePerPlate;
	private double billAmount;
	private double GST;	
	private double totalBillAmount;
	
	public BillingService() {
		System.out.println("BillingService : default Constructor () :: Method Called");
	}

	
	
	public BillingService(int numberOfPlates, double ratePerPlate, double billAmount, double gST,
			double totalBillAmount) {
		super();
		this.numberOfPlates = numberOfPlates;
		this.ratePerPlate = ratePerPlate;
		this.billAmount = billAmount;
		GST = gST;
		this.totalBillAmount = totalBillAmount;
	}



	public int getNumberOfPlates() {
		return numberOfPlates;
	}

	public void setNumberOfPlates(int numberOfPlates) {
		this.numberOfPlates = numberOfPlates;
	}

	public double getRatePerPlate() {
		return ratePerPlate;
	}

	public void setRatePerPlate(double ratePerPlate) {
		this.ratePerPlate = ratePerPlate;
	}

	public double getBillAmount() {
		return billAmount;
	}

	public void setBillAmount(double billAmount) {
		this.billAmount = billAmount;
	}

	public double getGST() {
		return GST;
	}

	public void setGST(double gST) {
		GST = gST;
	}

	public double getTotalBillAmount() {
		return totalBillAmount;
	}

	public void setTotalBillAmount(double totalBillAmount) {
		this.totalBillAmount = totalBillAmount;
	}



	@Override
	public String toString() {
		return "BillingService [numberOfPlates=" + numberOfPlates + ", ratePerPlate=" + ratePerPlate + ", billAmount="
				+ billAmount + ", GST=" + GST + ", totalBillAmount=" + totalBillAmount + "]";
	}
	
	

}
