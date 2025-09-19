package net.javaguides.banking.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import net.javaguides.banking.entity.Account;
//account repository for permorming crud operations
public interface AccountRepository extends JpaRepository <Account , Long>{

}	
