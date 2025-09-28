package com.example.banking_app.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class TransactionHistory {
	
	
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String type;  // "DEPOSIT" or "WITHDRAW"
	    private double amount;
	    private String remark;

	    private LocalDateTime timestamp;

	    @ManyToOne
	    @JoinColumn(name = "account_id")
	    private Account account;
	    
	    
	    

		public TransactionHistory() {
			//super();
			// TODO Auto-generated constructor stub
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public double getAmount() {
			return amount;
		}

		public void setAmount(double amount) {
			this.amount = amount;
		}

		public String getRemark() {
			return remark;
		}

		public void setRemark(String remark) {
			this.remark = remark;
		}

		public LocalDateTime getTimestamp() {
			return timestamp;
		}

		public void setTimestamp(LocalDateTime timestamp) {
			this.timestamp = timestamp;
		}

		public Account getAccount() {
			return account;
		}

		public void setAccount(Account account) {
			this.account = account;
		}


}
