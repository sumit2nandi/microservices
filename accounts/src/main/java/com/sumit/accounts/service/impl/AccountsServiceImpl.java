package com.sumit.accounts.service.impl;

import com.sumit.accounts.dto.CustomerDto;
import com.sumit.accounts.repository.AccountsRepository;
import com.sumit.accounts.repository.CustomerRepository;
import com.sumit.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDto customerDto) {

    }
}
