package model.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contract {

	private Integer number;
	private LocalDate Date;
	private Double totalValue;
	
	private List<Installment> installments = new ArrayList<>();

	public Integer getNumber() {
		return number;
	}

	public LocalDate getDate() {
		return Date;
	}

	public Double getTotalValue() {
		return totalValue;
	}

	public Contract(Integer number, LocalDate date, Double totalValue) {
		this.number = number;
		this.Date = date;
		this.totalValue = totalValue;
	}
	
	public List<Installment> getInstallments() {
		return installments;
	}
	
	public void addInstallment(Installment installment) {
	    installments.add(installment);
	}

	public void removeInstallment(Installment installment) {
	    installments.remove(installment);
	}
	
}
