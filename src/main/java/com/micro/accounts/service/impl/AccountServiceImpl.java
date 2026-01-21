package com.micro.accounts.service.impl;

import com.micro.accounts.dto.CustomerDTO;
import com.micro.accounts.repository.AccountRepository;
import com.micro.accounts.repository.CustomerRepository;
import com.micro.accounts.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService{

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;

    /**
     *
     * @param customerDTO
     */
    @Override
    public void createAccount(CustomerDTO customerDTO) {

    }
}
