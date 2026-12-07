package ma.xelops.accountservice;

import ma.xelops.accountservice.enums.AccountTyeEnum;
import ma.xelops.accountservice.service.EBankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(EBankService eBankService) {
        return args -> {
            eBankService.saveNewAccount(65000, AccountTyeEnum.CURRENT_ACCOUNT, "MAD", 1L);
            eBankService.saveNewAccount(12000, AccountTyeEnum.SAVING_ACCOUNT, "MAD", 1L);
            eBankService.saveNewAccount(3000, AccountTyeEnum.CURRENT_ACCOUNT, "MAD", 2L);
            for(var account : eBankService.getAllAccounts()){
                eBankService.credit(account.getId(), Math.random() * 250000);
                eBankService.debit(account.getId(), Math.random() * 2500);
            }
        };
    }
}
