package ma.xelops.accountservice.mcp;

import lombok.RequiredArgsConstructor;
import ma.xelops.accountservice.domain.Account;
import ma.xelops.accountservice.domain.AccountTransaction;
import ma.xelops.accountservice.enums.AccountTyeEnum;
import ma.xelops.accountservice.exception.BusinessException;
import ma.xelops.accountservice.service.EBankService;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@Component
@RequiredArgsConstructor
@CrossOrigin("*")
public class EBankMCPController {
    private final EBankService eBankService;

    @McpTool(description = "Save A New Account")
    public Account saveNewAccount(@McpArg(description = "The Initial Balance") double initialBalance,
                                  @McpArg(description = "The Account Type") AccountTyeEnum type,
                                  @McpArg(description = "The Currency") String currency,
                                  @McpArg(description = "The Customer Id") Long customerId) throws BusinessException {
        return eBankService.saveNewAccount(initialBalance, type, currency, customerId);
    }

    @McpTool(description = "Get Account By Id")
    public Account getAccountById(@McpArg(description = "The Account Id") String accountId) throws BusinessException {
        return eBankService.getAccountById(accountId);
    }

    @McpTool(description = "Get All Account")
    public List<Account> getAllAccounts() {
        return eBankService.getAllAccounts();
    }

    @McpTool(description = "Get Accounts By Customer Id")
    public List<Account> getAccountsByCustomerId(@McpArg(description = "The Customer Id") Long customerId) throws BusinessException {
        return eBankService.getAccountsByCustomerId(customerId);
    }

    @McpTool(description = "Credit An Account")
    public AccountTransaction credit(@McpArg(description = "The Account Id") String accountId,
                                     @McpArg(description = "The Amount To Credit") double amount) throws BusinessException {
        return eBankService.credit(accountId, amount);
    }

    @McpTool(description = "Debit An Account")
    public AccountTransaction debit(@McpArg(description = "Account Id") String accountId,
                                    @McpArg(description = "Amount To Debit") double amount) throws BusinessException {
        return eBankService.debit(accountId, amount);
    }

    @McpTool(description = "Transfer Amount From One Account To Another")
    public void transfer(@McpArg(description = "Debited Account Id") String debitedAccountId,
                         @McpArg(description = "Credited Account Id") String creditedAccountId,
                         @McpArg(description = "Amount To Transfer") double amount) throws BusinessException {
        eBankService.transfer(debitedAccountId, creditedAccountId, amount);
    }

}
