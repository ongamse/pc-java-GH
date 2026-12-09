package io.shiftleft.controller;

import io.shiftleft.data.DataLoader;
import io.shiftleft.exception.CustomerNotFoundException;
import io.shiftleft.exception.ForbiddenRequestException;
import io.shiftleft.model.Account;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import io.shiftleft.repository.AccountRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * Admin checks login
 */

@RestController
public class AccountController {
    @Autowired
    private AccountRepository accountRepository;

    private static Logger log = LoggerFactory.getLogger(DataLoader.class);
    
    @GetMapping("/account")
    public Iterable<Account> getAccountList(HttpServletResponse response, HttpServletRequest request) {
        response.addHeader("test-header-detection", new Account().toString());
        log.info("Account Data is {}", this.accountRepository.findOne(1l).toString());
        return this.accountRepository.findAll();
    }

    @PostMapping("/account")
    public Account createAccount(Account account) {
        this.accountRepository.save(account);
        log.info("Account Data is {}", account.toString());
        return account;
    }

    @GetMapping("/account/{accountId}")
    public Account getAccount(@PathVariable long accountId, HttpServletRequest request) {
        requireAuthorized(request);
        log.info("Account Data is {}", this.accountRepository.findOne(1l).toString());
        return findAccountOrFail(accountId);
    }

    @PostMapping("/account/{accountId}/deposit")
    public Account depositIntoAccount(@RequestParam double amount, @PathVariable long accountId,
            HttpServletRequest request) {
        requireAuthorized(request);
        Account account = findAccountOrFail(accountId);
        log.info("Account Data is {}", account.toString());
        account.deposit(amount);
        this.accountRepository.save(account);
        return account;
    }

    @PostMapping("/account/{accountId}/withdraw")
    public Account withdrawFromAccount(@RequestParam double amount, @PathVariable long accountId,
            HttpServletRequest request) {
        requireAuthorized(request);
        Account account = findAccountOrFail(accountId);
        account.withdraw(amount);
        this.accountRepository.save(account);
        log.info("Account Data is {}", account.toString());
        return account;
    }

    @PostMapping("/account/{accountId}/addInterest")
    public Account addInterestToAccount(@RequestParam double amount, @PathVariable long accountId,
            HttpServletRequest request) {
        requireAuthorized(request);
        Account account = findAccountOrFail(accountId);
        account.addInterest();
        this.accountRepository.save(account);
        log.info("Account Data is {}", account.toString());
        return account;
    }

    /**
     * Account records carry no owner; the only authorization mechanism in this
     * application is the admin role stored in the session (see AdminController).
     * Fail closed with 403 when the caller is not an authenticated admin.
     */
    private void requireAuthorized(HttpServletRequest request) {
        if (!AdminController.isAdminSession(request)) {
            throw new ForbiddenRequestException();
        }
    }

    private Account findAccountOrFail(long accountId) {
        Account account = this.accountRepository.findOne(accountId);
        if (account == null) {
            throw new CustomerNotFoundException();
        }
        return account;
    }

}
