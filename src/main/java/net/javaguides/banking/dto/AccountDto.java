package net.javaguides.banking.dto;

// DTO to transfer data between client and server
public class AccountDto {

    private Long id;
    private String accountHolderName;
    private double balance;

    // No-args constructor
    public AccountDto() {
    }

    // All-args constructor
    public AccountDto(Long id, String accountHolderName, double balance) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}



//package net.javaguides.banking.dto;
//
//import lombok.Data;
//import lombok.AllArgsConstructor;
//
////to transfer data between client and server
//@Data
//@AllArgsConstructor
//public class AccountDto {
//	
//	public AccountDto(Long id, String accountHolderName, double balance) {
//		// TODO Auto-generated constructor stub
//	}
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public String getAccountHolderName() {
//		return accountHolderName;
//	}
//	public void setAccountHolderName(String accountHolderName) {
//		this.accountHolderName = accountHolderName;
//	}
//	public double getBalance() {
//		return balance;
//	}
//	public void setBalance(double balance) {
//		this.balance = balance;
//	}
//	private Long id;
//	private String accountHolderName;
//	private double balance;
//}
