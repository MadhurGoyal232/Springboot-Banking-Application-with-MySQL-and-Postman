package net.javaguides.banking.service;

import java.util.List;

import net.javaguides.banking.dto.AccountDto;
//import net.javaguides.banking.entity.Account;

public interface AccountService {
	
	AccountDto createAccount(AccountDto account);
	
	AccountDto getAccountById(Long id);
	
	AccountDto deposit(Long id, double amount);
	
	AccountDto withdraw(Long id, double amount);
	
	List<AccountDto> getAllAccounts();
	
	void deleteAccount(Long id);
	
	AccountDto transfer(Long fromAccountId, Long toAccountId, double amount);

	
}
