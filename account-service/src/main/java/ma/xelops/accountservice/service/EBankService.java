package ma.xelops.accountservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.xelops.accountservice.domain.Account;
import ma.xelops.accountservice.domain.AccountTransaction;
import ma.xelops.accountservice.enums.AccountStatusEnum;
import ma.xelops.accountservice.enums.AccountTyeEnum;
import ma.xelops.accountservice.enums.TransactionTypeEnum;
import ma.xelops.accountservice.exception.AccountNotFoundException;
import ma.xelops.accountservice.exception.BusinessException;
import ma.xelops.accountservice.repositories.AccountRepository;
import ma.xelops.accountservice.repositories.AccountTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class EBankService {
    private final AccountRepository accountRepository;
    private final AccountTransactionRepository accountTransactionRepository;

    @Transactional
    public Account saveNewAccount(double initialBalance, AccountTyeEnum type,
                                  String currency, Long customerId) throws BusinessException {
        log.info("start service: saveNewAccount: initialBalance={}, type={}, currency={}, customerId={}", initialBalance, type, currency, customerId);
        if(initialBalance < 0) throw new BusinessException("The amount should be positive");
        Account account = buildAccount(initialBalance, type, currency, customerId);
        Account savedAccount = accountRepository.save(account);
        AccountTransaction accountTransaction = buildTransaction(initialBalance, TransactionTypeEnum.CREDIT, savedAccount);
        accountTransactionRepository.save(accountTransaction);
        log.info("end service: saveNewAccount: initialBalance={}, type={}, currency={}, customerId={}", initialBalance, type, currency, customerId);
        return savedAccount;

    }

    public Account getAccountById(String accountId) throws BusinessException {
        log.info("start service: getAccountById: accountId={}", accountId);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountNotFoundException(accountId));
        log.info("end service: getAccountById: accountId={}", accountId);
        return account;
    }

    public List<Account> getAllAccounts() {
        log.info("start service: getAllAccounts");
        List<Account> accounts = accountRepository.findAll();
        log.info("end service: getAllAccounts");
        return accounts;
    }

    public List<Account> getAccountsByCustomerId(Long customerId) throws BusinessException {
        log.info("start service: getAccountsByCustomerId: customerId={}", customerId);
        List<Account> accounts = accountRepository.findByCustomerId(customerId);
        log.info("end service: getAccountsByCustomerId: customerId={}", customerId);
        return accounts;
    }

    @Transactional
    public AccountTransaction credit(String accountId, double amount) throws BusinessException {
        log.info("start service: credit: accountId={}, amount={}", accountId, amount);
        if(amount < 0) throw new BusinessException("The amount should be positive");
        Account account = getAccountById(accountId);
        account.setBalance(account.getBalance() + amount);
        Account savedAccount = accountRepository.save(account);
        AccountTransaction accountTransaction = buildTransaction(amount, TransactionTypeEnum.CREDIT, savedAccount);
        AccountTransaction savedTransaction = accountTransactionRepository.save(accountTransaction);
        log.info("end service: credit: accountId={}, amount={}", accountId, amount);
        return savedTransaction;
    }

    @Transactional
    public AccountTransaction debit(String accountId, double amount) throws BusinessException {
        log.info("start service: debit: accountId={}, amount={}", accountId, amount);
        if(amount < 0) throw new BusinessException("The amount should be positive");
        Account account = getAccountById(accountId);
        if(account.getBalance() < amount) throw new BusinessException("Insufficient balance");
        account.setBalance(account.getBalance() - amount);
        Account savedAccount = accountRepository.save(account);
        AccountTransaction accountTransaction = buildTransaction(amount, TransactionTypeEnum.DEBIT, savedAccount);
        AccountTransaction savedTransaction = accountTransactionRepository.save(accountTransaction);
        log.info("end service: debit: accountId={}, amount={}", accountId, amount);
        return savedTransaction;
    }

    @Transactional
    public void transfer(String debitedAccountId, String creditedAccountId, double amount) throws BusinessException {
        credit(creditedAccountId, amount);
        debit(debitedAccountId, amount);
    }

    private static AccountTransaction buildTransaction(double initialBalance, TransactionTypeEnum type, Account savedAccount) {
        return AccountTransaction.builder()
                .account(savedAccount)
                .amount(initialBalance)
                .type(type)
                .createdAt(LocalDateTime.now())
                .build();
    }



    private static Account buildAccount(double initialBalance, AccountTyeEnum type, String currency, Long customerId) {
        return Account.builder()
                .id(UUID.randomUUID().toString())
                .balance(initialBalance)
                .type(type)
                .status(AccountStatusEnum.CREATED)
                .currency(currency)
                .customerId(customerId)
                .createdAt(LocalDateTime.now())
                .build();
    }
}
