package in.siddharth.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.siddharth.entiy.Account;
import in.siddharth.entiy.AccountPK;

public interface AccountRepository extends JpaRepository<Account , AccountPK>{

}
