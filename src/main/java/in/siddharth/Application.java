package in.siddharth;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.siddharth.entiy.Account;
import in.siddharth.entiy.AccountPK;
import in.siddharth.repo.AccountRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		AccountRepository repo = context.getBean(AccountRepository.class);
		
		AccountPK pk = new AccountPK();
			pk.setAccNum(9999510);
			pk.setAccType("saving");
			
			Account ac = new Account();
			ac.setBranch("Satara");
			ac.setHolderName("Siddharth");
			ac.setAccountPK(pk);
			
			repo.save(ac);
			
			System.out.println("Record Inserted ! ! ! ");
			
	}

}
